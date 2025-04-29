package kg.attractor.movie_review.service.impl;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.exceptions.EmailAlreadyExistsException;
import kg.attractor.movie_review.exceptions.RoleNotFoundException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.model.Role;
import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.repositories.RoleRepository;
import kg.attractor.movie_review.repositories.UserRepository;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import kg.attractor.movie_review.service.VacancyService;
import kg.attractor.movie_review.util.CommonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Lazy
    @Autowired
    private ResumeService resumeService;
    @Lazy
    @Autowired
    private VacancyService vacancyService;

    @Override
    public void register(RegistrationDto registrationDto) {
        if (userRepository.existsByEmail(registrationDto.getEmail())) {
            throw new EmailAlreadyExistsException();
        }

        String roleName = registrationDto.getAccountType().toUpperCase();
        Role role = roleRepository.findByRole(roleName)
                .orElseThrow(RoleNotFoundException::new);

        User user = User.builder()
                .name(registrationDto.getName())
                .surname(registrationDto.getSurname())
                .age(registrationDto.getAge())
                .email(registrationDto.getEmail())
                .password(passwordEncoder.encode(registrationDto.getPassword()))
                .phoneNumber(registrationDto.getPhoneNumber())
                .roles(Set.of(role))
                .enabled(true)
                .build();

        userRepository.save(user);
    }

    @Override
    @Transactional
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(UserNotFoundException::new);
        Hibernate.initialize(user.getRoles());
        return convertToDto(user);
    }

    @Override
    @Transactional
    public List<UserDto> getUsersByName(String name) {
        return userRepository.findAllByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    @Override
    @Transactional
    public UserDto getUserByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber)
                .map(this::convertToDto)
                .orElseThrow(UserNotFoundException::new);
    }

    @Override
    @Transactional
    public List<UserDto> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    @Override
    @Transactional
    public UserDto getUserById(int id) {
        return userRepository.findById(id)
                .map(this::convertToDto)
                .orElseThrow(UserNotFoundException::new);
    }

    @Override
    public void updateUser(int userId, UserDto userDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setAge(userDto.getAge());
        user.setPhoneNumber(userDto.getPhoneNumber());

        if (userDto.getAvatar() != null && !userDto.getAvatar().isEmpty()) {
            user.setAvatar(userDto.getAvatar());
        }

        userRepository.save(user);
    }

    @Override
    @Transactional
    public boolean haveUserInSystem(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional
    public String determineUserType(int userId) {
        if (!vacancyService.getVacancyEntitiesByAuthor(userId).isEmpty()) {
            return "EMPLOYER";
        }

        if (!resumeService.getResumeEntitiesByUserId(userId).isEmpty()) {
            return "APPLICANT";
        }

        return "GUEST";
    }


    private UserDto convertToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .age(user.getAge())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .avatar(user.getAvatar())
                .roleId(user.getRoles().stream().map(Role::getId).collect(Collectors.toSet()))
                .build();
    }

    @Override
    public User getUserEntityById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
    }

    @Override
    public User getUserEntityByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    private void updateResetPasswordToken(String token, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Could not find any user with the email " + email));
        user.setResetPasswordToken(token);
        userRepository.saveAndFlush(user);
    }

    @Override
    public User getByResetPasswordToken(String token) {
        return userRepository.findByResetPasswordToken(token).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Override
    public void updatePassword(User user, String newPassword) {
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        user.setResetPasswordToken(null);
        userRepository.saveAndFlush(user);
    }

    @Override
    public void makeResetPasswdLink(HttpServletRequest request) throws UsernameNotFoundException, MessagingException, UnsupportedEncodingException {
        String email = request.getParameter("email");
        String token = UUID.randomUUID().toString();
        updateResetPasswordToken(token, email);
        String resetPasswordLnk = CommonUtils.getSiteUrl(request) + "/web/auth/resetPassword?token=" + token;
        emailService.sendEmail(email, resetPasswordLnk);
    }
}