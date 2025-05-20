package kg.attractor.movie_review.service.impl;

import jakarta.transaction.Transactional;
import kg.attractor.movie_review.dto.EducationDto;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.dto.ResumeRequest;
import kg.attractor.movie_review.dto.WorkExperienceDto;
import kg.attractor.movie_review.exceptions.CategoryNotFoundException;
import kg.attractor.movie_review.exceptions.ResumeNotFoundException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.model.*;
import kg.attractor.movie_review.repositories.*;
import kg.attractor.movie_review.service.CategoryService;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeServiceImpl implements ResumeService {
    @Lazy
    @Autowired
    private CategoryService categoryService;
    @Lazy
    @Autowired
    private UserService userService;
    private final ResumeRepository resumeRepository;
    private final EducationRepository educationRepository;
    private final WorkExperienceRepository workExperienceRepository;

    @Override
    @Transactional
    public List<ResumeDto> getAllResumes() {
        return resumeRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public List<ResumeDto> getResumesByCategory(int categoryId) {
        Category category = categoryService.getCategoryById(categoryId);
        return resumeRepository.findAllByCategory(category).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public List<ResumeDto> getResumesByUserId(int userId) {
        User user = userService.getUserEntityById(userId);
        return resumeRepository.findAllByApplicant(user).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ResumeDto getResumeById(int id) {
        return convertToDto(resumeRepository.findById(id).orElseThrow(ResumeNotFoundException::new));
    }

    @Override
    public int createResume(ResumeRequest request, int applicantId) {
        validateWorkExperience(request.getWorkExperience());
        validateEducation(request.getEducation());

        Category category = categoryService.getCategoryById(request.getCategoryId());
        if (category == null) {
            throw new CategoryNotFoundException();
        }

        User applicant = userService.getUserEntityById(applicantId);
        if (applicant == null) {
            throw new UserNotFoundException();
        }

        Resume resume = convertToEntity(request, applicant, category);
        Resume savedResume = resumeRepository.save(resume);

        List<EducationInfo> educations = request.getEducation().stream()
                .map(dto -> convertToEducationEntity(dto, savedResume))
                .collect(Collectors.toList());
        educationRepository.saveAll(educations);

        List<WorkExperienceInfo> experiences = request.getWorkExperience().stream()
                .map(dto -> convertToWorkExperienceEntity(dto, savedResume))
                .collect(Collectors.toList());
        workExperienceRepository.saveAll(experiences);

        return savedResume.getId();
    }

    private void saveEducations(List<EducationDto> educationDtos, Resume resume) {
        List<EducationInfo> educations = educationDtos.stream()
                .map(dto -> convertToEducationEntity(dto, resume))
                .collect(Collectors.toList());
        educationRepository.saveAll(educations);
    }

    private void saveWorkExperiences(List<WorkExperienceDto> experienceDtos, Resume resume) {
        List<WorkExperienceInfo> experiences = experienceDtos.stream()
                .map(dto -> convertToWorkExperienceEntity(dto, resume))
                .collect(Collectors.toList());
        workExperienceRepository.saveAll(experiences);
    }

    @Override
    public void updateResume(int id, ResumeRequest request, int userId) {
        Resume resume = resumeRepository.findById(id)
                .orElseThrow(ResumeNotFoundException::new);

        if (resume.getApplicant().getId() != userId) {
            throw new SecurityException("User is not owner of this resume");
        }

        Category category = categoryService.getCategoryById(request.getCategoryId());
        if (category == null) {
            throw new CategoryNotFoundException();
        }

        updateResumeFields(resume, request, category);
        updateEducations(request.getEducation(), resume);
        updateWorkExperiences(request.getWorkExperience(), resume);

        resumeRepository.save(resume);
    }

    private void updateResumeFields(Resume resume, ResumeRequest request, Category category) {
        resume.setName(request.getName());
        resume.setCategory(category);
        resume.setSalary(request.getSalary());
        resume.setActive(request.isActive());
        resume.setUpdatedTime(LocalDateTime.now());
    }

    private void updateEducations(List<EducationDto> educationDtos, Resume resume) {
        educationRepository.deleteByResume(resume);
        saveEducations(educationDtos, resume);
    }

    private void updateWorkExperiences(List<WorkExperienceDto> experienceDtos, Resume resume) {
        workExperienceRepository.deleteByResume(resume);
        saveWorkExperiences(experienceDtos, resume);
    }

    @Override
    public void deleteResume(int id, int userId) {
        Resume resume = resumeRepository.findById(id)
                .orElseThrow(ResumeNotFoundException::new);

        if (resume.getApplicant().getId() != userId) {
            throw new SecurityException("User is not owner of this resume");
        }

        resumeRepository.delete(resume);
    }

    private ResumeDto convertToDto(Resume resume) {
        return ResumeDto.builder()
                .id(resume.getId())
                .applicantId(resume.getApplicant().getId())
                .name(resume.getName())
                .categoryId(resume.getCategory().getId())
                .salary(resume.getSalary())
                .isActive(resume.isActive())
                .createdDate(resume.getCreatedDate())
                .updatedTime(resume.getUpdatedTime())
                .education(convertEducationToDtos(resume.getEducationInfos()))
                .workExperience(convertWorkExperienceToDtos(resume.getWorkExperience()))
                .build();
    }

    private List<EducationDto> convertEducationToDtos(List<EducationInfo> educations) {
        return educations.stream()
                .map(this::convertEducationToDto)
                .collect(Collectors.toList());
    }

    private EducationDto convertEducationToDto(EducationInfo education) {
        return EducationDto.builder()
                .id(education.getId())
                .resumeId(education.getResume().getId())
                .institution(education.getInstitution())
                .program(education.getProgram())
                .degree(education.getDegree())
                .startDate(education.getStartDate() != null ? education.getStartDate().toLocalDate() : null)
                .endDate(education.getEndDate() != null ? education.getEndDate().toLocalDate() : null)
                .build();
    }

    private List<WorkExperienceDto> convertWorkExperienceToDtos(List<WorkExperienceInfo> experiences) {
        return experiences.stream()
                .map(this::convertWorkExperienceToDto)
                .collect(Collectors.toList());
    }

    private WorkExperienceDto convertWorkExperienceToDto(WorkExperienceInfo experience) {
        return WorkExperienceDto.builder()
                .id(experience.getId())
                .resumeId(experience.getResume().getId())
                .companyName(experience.getCompanyName())
                .position(experience.getPosition())
                .years(experience.getYears())
                .responsibilities(experience.getResponsibilities())
                .build();
    }

    private Resume convertToEntity(ResumeRequest request, User applicant, Category category) {
        return Resume.builder()
                .applicant(applicant)
                .category(category)
                .name(request.getName())
                .salary(request.getSalary())
                .isActive(request.isActive())
                .createdDate(LocalDateTime.now())
                .updatedTime(LocalDateTime.now())
                .build();
    }

    private EducationInfo convertToEducationEntity(EducationDto dto, Resume resume) {
        return EducationInfo.builder()
                .resume(resume)
                .institution(dto.getInstitution())
                .program(dto.getProgram())
                .degree(dto.getDegree())
                .startDate(dto.getStartDate() != null ? dto.getStartDate().atStartOfDay() : null)
                .endDate(dto.getEndDate() != null ? dto.getEndDate().atStartOfDay() : null)
                .build();
    }

    private WorkExperienceInfo convertToWorkExperienceEntity(WorkExperienceDto dto, Resume resume) {
        return WorkExperienceInfo.builder()
                .resume(resume)
                .companyName(dto.getCompanyName())
                .position(dto.getPosition())
                .years(dto.getYears())
                .responsibilities(dto.getResponsibilities())
                .build();
    }

    private void validateWorkExperience(List<WorkExperienceDto> workExperience) {
        if (workExperience == null || workExperience.isEmpty()) {
            throw new IllegalArgumentException("Work experience cannot be empty");
        }

        workExperience.forEach(exp -> {
            if (exp.getYears() == null || exp.getYears() < 0) {
                throw new IllegalArgumentException("Years must be positive number");
            }
            if (exp.getCompanyName() == null || exp.getCompanyName().isBlank()) {
                throw new IllegalArgumentException("Company name is required");
            }
            if (exp.getPosition() == null || exp.getPosition().isBlank()) {
                throw new IllegalArgumentException("Position is required");
            }
        });
    }

    private void validateEducation(List<EducationDto> education) {
        if (education == null || education.isEmpty()) {
            throw new IllegalArgumentException("Education cannot be empty");
        }

        education.forEach(edu -> {
            if (edu.getInstitution() == null || edu.getInstitution().isBlank()) {
                throw new IllegalArgumentException("Institution is required");
            }
        });
    }

    @Override
    public List<ResumeDto> getResumes(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize, Sort.by("createdDate").descending());
        return resumeRepository.findAll(pageable)
                .map(this::convertToDto)
                .getContent();
    }

    @Override
    public int countTotalPages(int pageSize) {
        return (int) Math.ceil((double) resumeRepository.count() / pageSize);
    }

    @Override
    public int checkPage(Integer page, int pageSize) {
        if (page == null || page < 1) return 1;
        int total = countTotalPages(pageSize);
        return Math.min(page, total);
    }

    @Override
    public Resume getResumeEntityById(int id) {
        return resumeRepository.findById(id)
                .orElseThrow(ResumeNotFoundException::new);
    }

    @Override
    public List<Resume> getResumeEntitiesByUserId(int userId) {
        User user = userService.getUserEntityById(userId);
        return resumeRepository.findByApplicant(user);
    }
}