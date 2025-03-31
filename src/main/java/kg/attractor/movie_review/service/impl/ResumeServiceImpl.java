package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.ResumeDao;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.dto.ResumeRequest;
import kg.attractor.movie_review.exceptions.ResumeNotFoundException;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import kg.attractor.movie_review.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {
    private final ResumeDao resumeDao;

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
    public int createResume(ResumeRequest resumeRequest) {
        Resume resume = new Resume();
        resume.setApplicantId(resumeRequest.getApplicantId());
        resume.setName(resumeRequest.getName());
        resume.setCategoryId(resumeRequest.getCategoryId());
        resume.setSalary(resumeRequest.getSalary());
        resume.setActive(resumeRequest.getActive());
        resume.setCreatedDate(LocalDateTime.now());
        resume.setUpdatedTime(LocalDateTime.now());

        int resumeId = resumeDao.createResume(resume);

        resumeRequest.getEducation().forEach(e -> {
            e.setResumeId(resumeId);
            resumeDao.addEducationInfo(e);
        });

        resumeRequest.getWorkExperience().forEach(e -> {
            e.setResumeId(resumeId);
            resumeDao.addWorkExperience(e);
        });

        return resumeId;
    }

    @Override
    public void updateResume(int id, ResumeRequest resumeRequest) {
        Resume resume = resumeDao.getResumeById(id)
                .orElseThrow(ResumeNotFoundException::new);

        resume.setName(resumeRequest.getName());
        resume.setCategoryId(resumeRequest.getCategoryId());
        resume.setSalary(resumeRequest.getSalary());
        resume.setActive(resumeRequest.getActive());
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
}