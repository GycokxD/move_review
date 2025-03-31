package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.ResumeDao;
import kg.attractor.movie_review.dto.ResumeDto;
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
    public int createResume(ResumeDto resumeDto) {
        Resume resume = new Resume();
        resume.setApplicantId(resumeDto.getApplicantId());
        resume.setName(resumeDto.getName());
        resume.setCategoryId(resumeDto.getCategoryId());
        resume.setSalary(resumeDto.getSalary());
        resume.setActive(resumeDto.isActive());
        resume.setCreatedDate(resumeDto.getCreatedDate());
        resume.setUpdatedTime(resumeDto.getUpdatedTime());

        int resumeId = resumeDao.createResume(resume);
        resumeDto.getEducation().forEach(e -> {
            e.setResumeId(resumeId);
            resumeDao.addEducationInfo(e);
        });
        resumeDto.getWorkExperience().forEach(e -> {
            e.setResumeId(resumeId);
            resumeDao.addWorkExperience(e);
        });
        return resumeId;
    }

    @Override
    public void updateResume(ResumeDto resumeDto) {
        Resume resume = resumeDao.getResumeById(resumeDto.getId())
                .orElseThrow(ResumeNotFoundException::new);

        resume.setName(resumeDto.getName());
        resume.setCategoryId(resumeDto.getCategoryId());
        resume.setSalary(resumeDto.getSalary());
        resume.setActive(resumeDto.isActive());
        resume.setUpdatedTime(LocalDateTime.now());

        resumeDao.updateResume(resume);

        resumeDao.deleteEducationByResumeId(resume.getId());
        resumeDto.getEducation().forEach(e -> {
            e.setResumeId(resume.getId());
            resumeDao.addEducationInfo(e);
        });

        resumeDao.deleteWorkExperienceByResumeId(resume.getId());
        resumeDto.getWorkExperience().forEach(e -> {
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
                .build();
    }

    @Override
    public List<ResumeDto> getAllResumes() {
        return resumeDao.getAllResumes().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
}