package kg.attractor.movie_review.service.impl;

import jakarta.transaction.Transactional;
import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.exceptions.EmailAlreadyExistsException;
import kg.attractor.movie_review.exceptions.RoleNotFoundException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.model.Authority;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.Role;
import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.repositories.*;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Hibernate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final AuthorityRepository authorityRepository;
    private final VacancyRepository vacancyRepository;
    private final ResumeRepository resumeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(RegistrationDto registrationDto) {
        if (userRepository.existsByEmail(registrationDto.getEmail())) {
            throw new EmailAlreadyExistsException();
        }

        String authorityName = registrationDto.getAccountType().toUpperCase();
        Authority authority = authorityRepository.findByAuthority(authorityName)
                .orElseThrow(RoleNotFoundException::new);

        Role role = roleRepository.findByAuthority(authority)
                .orElseThrow(RoleNotFoundException::new);

        User user = User.builder()
                .name(registrationDto.getName())
                .surname(registrationDto.getSurname())
                .age(registrationDto.getAge())
                .email(registrationDto.getEmail())
                .password(passwordEncoder.encode(registrationDto.getPassword()))
                .phoneNumber(registrationDto.getPhoneNumber())
                .role(role)
                .enabled(true)
                .build();

        userRepository.save(user);
    }

    private Authority createAuthority(String authorityName) {
        Authority newAuthority = Authority.builder()
                .authority(authorityName)
                .build();
        return authorityRepository.save(newAuthority);
    }

    private Role createRoleWithAuthority(Authority authority) {
        Role newRole = Role.builder()
                .authority(authority)
                .build();
        return roleRepository.save(newRole);
    }

    @Override
    @Transactional
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(UserNotFoundException::new);
        Hibernate.initialize(user.getRole().getAuthority());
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
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities(user.getRole().getAuthority().getAuthority())
                .build();
    }

    @Override
    @Transactional
    public boolean haveUserInSystem(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional
    public String determineUserType(int userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);

        if (!vacancyRepository.findAllByAuthor(user).isEmpty()) {
            return "EMPLOYER";
        }

        if (!resumeRepository.findAllByApplicant(user).isEmpty()) {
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
                .roleId(user.getRole().getId())
                .build();
    }

    @Override
    public User getUserEntityById(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
    }

    @Transactional
    @Override
    public User getUserEntityByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Transactional
    @Override
    public List<Resume> getUserResumes(String email) {
        User user = getUserEntityByEmail(email);
        return resumeRepository.findByApplicant(user);
    }
}