package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.ResumeDao;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.exceptions.ResumeNotFoundException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import kg.attractor.movie_review.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {
    private final ResumeDao resumeDao;

    @Override
    public List<Resume> getResumesByCategory(int categoryId) {
        List<Resume> resumes = resumeDao.getResumesByCategory(categoryId);
        if (resumes.isEmpty()) {
            throw new ResumeNotFoundException();
        }
        return resumes;
    }

    @Override
    public List<Resume> getResumesByUserId(int userId) {
        List<Resume> resumes = resumeDao.getResumesByUserId(userId);
        if (resumes.isEmpty()) {
            throw new ResumeNotFoundException();
        }
        return resumes;
    }

    @Override
    public ResumeDto getResumeById(int id) {
        Resume resume = resumeDao.getResumeById(id)
                .orElseThrow(UserNotFoundException::new);
        return ResumeDto.builder()
                .id(resume.getId())
                .applicantId(resume.getApplicantId())
                .name(resume.getName())
                .categoryId(resume.getCategoryId())
                .salary(resume.getSalary())
                .isActive(resume.isActive())
                .createdDate(resume.getCreatedDate())
                .updatedTime(resume.getUpdatedTime())
                .build();
    }

    @Override
    public int createResume(Resume resume, List<EducationInfo> education, List<WorkExperienceInfo> experience) {
        int resumeId = resumeDao.createResume(resume);

        education.forEach(e -> {
            e.setResumeId(resumeId);
            resumeDao.addEducationInfo(e);
        });

        experience.forEach(e -> {
            e.setResumeId(resumeId);
            resumeDao.addWorkExperience(e);
        });

        return resumeId;
    }

    @Override
    public void updateResume(Resume resume) {
        resumeDao.updateResume(resume);
    }

    @Override
    public void deleteResume(int id) {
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
                .build();
    }

    @Override
    public List<ResumeDto> getAllResumes() {
        return resumeDao.getAllResumes().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
}