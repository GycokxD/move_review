package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.RespondedApplicantDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.exceptions.EmailAlreadyExistsException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.exceptions.VacancyNotFoundException;
import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.model.Vacancy;
import kg.attractor.movie_review.repositories.ResumeRepository;
import kg.attractor.movie_review.repositories.UserRepository;
import kg.attractor.movie_review.repositories.VacancyRepository;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final VacancyRepository vacancyRepository;
    private final ResumeRepository resumeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(RegistrationDto registrationDto, String accountType) {
        if (haveUserInSystem(registrationDto.getEmail())) {
            throw new EmailAlreadyExistsException();
        }

        User user = new User();
        user.setName(registrationDto.getName());
        user.setSurname(registrationDto.getSurname());
        user.setAge(registrationDto.getAge());
        user.setEmail(registrationDto.getEmail());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setPhoneNumber(registrationDto.getPhoneNumber());
        user.setEnabled(true);

        String role = "APPLICANT".equalsIgnoreCase(accountType) ? "APPLICANT" : "EMPLOYER";
        user.setRoleId(role.equals("APPLICANT") ? 2 : 1);

        userDao.create(user);
    }

    @Override
    public void register(RegistrationDto registrationDto) {
        if (haveUserInSystem(registrationDto.getEmail())) {
            throw new EmailAlreadyExistsException();
        }

        User user = new User();
        user.setName(registrationDto.getName());
        user.setSurname(registrationDto.getSurname());
        user.setAge(registrationDto.getAge());
        user.setEmail(registrationDto.getEmail());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        user.setPhoneNumber(registrationDto.getPhoneNumber());
        user.setEnabled(true);

        String role = "APPLICANT".equalsIgnoreCase(registrationDto.getAccountType()) ?
                "APPLICANT" : "EMPLOYER";
        user.setRoleId(role.equals("APPLICANT") ? 2 : 1);

        userDao.create(user);
    }

    @Override
    public void login(String email, String password) {
        //TODO реализовать логику входа в систему
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userDao.getUserByEmail(email)
                .orElseThrow(UserNotFoundException::new);
        return convertToDto(user);
    }

    @Override
    public List<UserDto> getUsersByName(String name) {
        List<User> users = userDao.getUsersByName(name);
        return users.stream().map(this::convertToDto).toList();
    }

    @Override
    public UserDto getUserByPhoneNumber(String phoneNumber) {
        User user = userDao.getUserByPhoneNumber(phoneNumber)
                .orElseThrow(UserNotFoundException::new);
        return convertToDto(user);
    }

    @Override
    public List<UserDto> getUsers() {
        List<User> list = userDao.getUsers();
        return list.stream().map(this::convertToDto).toList();
    }

    @Override
    public UserDto getUserById(int id) {
        User user = userDao.getUserById(id)
                .orElseThrow(UserNotFoundException::new);
        return convertToDto(user);
    }

    @Override
    public void addUser(UserDto userDto) {
        User user = new User();
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());
        user.setEmail(userDto.getEmail());
        user.setSurname(userDto.getSurname());
        user.setAge(userDto.getAge());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setAvatar(userDto.getAvatar());

        userDao.create(user);
    }

    @Override
    public int createUserAndReturnId(UserDto userDto) {
        User user = new User();
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());
        user.setEmail(userDto.getEmail());
        user.setSurname(userDto.getSurname());
        user.setAge(userDto.getAge());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setAvatar(userDto.getAvatar());

        return userDao.createAndReturnId(user);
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
                .build();
    }

    @Override
    public List<RespondedApplicantDto> getRespondedApplicantsByVacancyId(int vacancyId) {
        List<RespondedApplicant> respondedApplicants = vacancyDao.getRespondedApplicantsByVacancyId(vacancyId);

        if (respondedApplicants.isEmpty()) {
            throw new VacancyNotFoundException();
        }

        return respondedApplicants.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private RespondedApplicantDto convertToDto(RespondedApplicant respondedApplicant) {
        return RespondedApplicantDto.builder()
                .id(respondedApplicant.getId())
                .resumeId(respondedApplicant.getResumeId())
                .vacancyId(respondedApplicant.getVacancyId())
                .confirmation(respondedApplicant.isConfirmation())
                .build();
    }

    @Override
    public void updateUser(int userId, UserDto userDto) {
        User user = userDao.getUserById(userId)
                .orElseThrow(UserNotFoundException::new);

        if (userDto.getAvatar() != null) {
            user.setAvatar(userDto.getAvatar());
        }

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setAge(userDto.getAge());
        user.setPhoneNumber(userDto.getPhoneNumber());

        userDao.updateUser(user);
        log.info("Updated user: {}", user);
    }

    @Override
    public String determineUserType(int userId) {
        List<Vacancy> userVacancies = vacancyDao.getVacanciesByAuthor(userId);
        if (!userVacancies.isEmpty()) {
            return "EMPLOYER";
        }

        List<Resume> userResumes = resumeDao.getResumesByUserId(userId);
        if (!userResumes.isEmpty()) {
            return "APPLICANT";
        }

        return "APPLICANT";
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userDao.getUserByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .roles(determineUserType(user.getId()))
                .build();
    }

    @Override
    public boolean haveUserInSystem(String email) {
        return userDao.haveUserInSystem(email);
    }
}