package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.CategoryDao;
import kg.attractor.movie_review.dao.ResumeDao;
import kg.attractor.movie_review.dao.UserDao;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.dto.ResumeRequest;
import kg.attractor.movie_review.exceptions.CategoryNotFoundException;
import kg.attractor.movie_review.exceptions.ResumeNotFoundException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import kg.attractor.movie_review.service.ResumeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeServiceImpl implements ResumeService {
    private final ResumeDao resumeDao;
    private final UserDao userDao;
    private final CategoryDao categoryDao;

    @Override
    public List<ResumeDto> getResumesByCategory(int categoryId) {
        List<Resume> resumes = resumeDao.getResumesByCategory(categoryId);
        if (resumes.isEmpty()) {
            throw new ResumeNotFoundException();
        }
        return resumes.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Override
    public List<ResumeDto> getResumesByUserId(int userId) {
        List<Resume> resumes = resumeDao.getResumesByUserId(userId);
        if (resumes.isEmpty()) {
            throw new ResumeNotFoundException();
        }
        return resumes.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Override
    public ResumeDto getResumeById(int id) {
        Resume resume = resumeDao.getResumeById(id)
                .orElseThrow(ResumeNotFoundException::new);
        return convertToDto(resume);
    }

    @Override
    public int createResume(ResumeRequest request, int applicantId) {
        validateWorkExperience(request.getWorkExperience());

        if (!categoryDao.existsById(request.getCategoryId())) {
            throw new CategoryNotFoundException();
        }

        userDao.getUserById(applicantId)
                .orElseThrow(UserNotFoundException::new);

        Resume resume = convertToEntity(request, applicantId);
        int resumeId = resumeDao.createResume(resume);

        saveEducation(resumeId, request.getEducation());
        saveWorkExperience(resumeId, request.getWorkExperience());

        return resumeId;
    }

    private void saveEducation(int resumeId, List<EducationInfo> education) {
        education.forEach(e -> {
            e.setResumeId(resumeId);
            resumeDao.addEducationInfo(e);
        });
    }

    private void saveWorkExperience(int resumeId, List<WorkExperienceInfo> workExperience) {
        workExperience.forEach(we -> {
            we.setResumeId(resumeId);
            resumeDao.addWorkExperience(we);
        });
    }

    @Override
    public void updateResume(int id, ResumeRequest resumeRequest) {
        log.info("Обновление резюме ID: {}", id);

        validateWorkExperience(resumeRequest.getWorkExperience());

        Resume resume = resumeDao.getResumeById(id)
                .orElseThrow(ResumeNotFoundException::new);


        if (!categoryDao.existsById(resumeRequest.getCategoryId())) {
            throw new CategoryNotFoundException();
        }

        resume.setName(resumeRequest.getName());
        resume.setCategoryId(resumeRequest.getCategoryId());
        resume.setSalary(resumeRequest.getSalary());
        resume.setActive(resumeRequest.isActive());
        resume.setUpdatedTime(LocalDateTime.now());

        resumeDao.updateResume(resume);
        resumeDao.deleteEducationByResumeId(resume.getId());
        resumeDao.deleteWorkExperienceByResumeId(resume.getId());

        resumeRequest.getEducation().forEach(e -> {
            e.setResumeId(resume.getId());
            resumeDao.addEducationInfo(e);
        });

        resumeRequest.getWorkExperience().forEach(e -> {
            e.setResumeId(resume.getId());
            resumeDao.addWorkExperience(e);
        });
    }

    @Override
    public void updateResume(int id, ResumeRequest request, int userId) {
        Resume existing = resumeDao.getResumeById(id)
                .orElseThrow(ResumeNotFoundException::new);

        existing.setName(request.getName());
        existing.setCategoryId(request.getCategoryId());
        existing.setSalary(request.getSalary());
        existing.setActive(request.isActive());
        existing.setUpdatedTime(LocalDateTime.now());

        resumeDao.deleteEducationByResumeId(id);
        request.getEducation().forEach(edu -> {
            edu.setResumeId(id);
            resumeDao.addEducationInfo(edu);
        });

        resumeDao.deleteWorkExperienceByResumeId(id);
        request.getWorkExperience().forEach(work -> {
            work.setResumeId(id);
            resumeDao.addWorkExperience(work);
        });

        resumeDao.updateResume(existing);
    }

    @Override
    public void deleteResume(int id) {
        log.info("Удаление резюме ID: {}", id);
        resumeDao.deleteResume(id);
    }

    private ResumeDto convertToDto(Resume resume) {
        return ResumeDto.builder()
                .id(resume.getId())
                .applicantId(resume.getApplicantId())
                .name(resume.getName())
                .categoryId(resume.getCategoryId())
                .salary(resume.getSalary())
                .isActive(resume.isActive())
                .createdDate(resume.getCreatedDate())
                .updatedTime(resume.getUpdatedTime())
                .education(resumeDao.getEducationByResumeId(resume.getId()))
                .workExperience(resumeDao.getWorkExperienceByResumeId(resume.getId()))
                .build();
    }

    @Override
    public List<ResumeDto> getAllResumes() {
        return resumeDao.getAllResumes().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private void validateWorkExperience(List<WorkExperienceInfo> workExperience) {
        if (workExperience == null || workExperience.isEmpty()) {
            throw new IllegalArgumentException("Опыт работы не указан");
        }

        for (WorkExperienceInfo exp : workExperience) {
            if (exp.getYears() == null || exp.getYears() < 0) {
                throw new IllegalArgumentException(
                        "Опыт работы должен быть положительным числом"
                );
            }
            if (exp.getCompanyName() == null || exp.getCompanyName().isBlank()) {
                throw new IllegalArgumentException(
                        "Название компании обязательно"
                );
            }
        }
    }

    private Resume convertToEntity(ResumeRequest request, int applicantId) {
        return Resume.builder()
                .applicantId(applicantId)
                .name(request.getName())
                .categoryId(request.getCategoryId())
                .salary(request.getSalary())
                .isActive(request.isActive())
                .createdDate(LocalDateTime.now())
                .updatedTime(LocalDateTime.now())
                .build();
    }
}