package kg.attractor.movie_review.service;

import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;

import java.util.List;

public interface ResumeService {
    List<ResumeDto> getResumesByCategory(int categoryId);

    List<ResumeDto> getResumesByUserId(int userId);

    ResumeDto getResumeById(int id);

    int createResume(ResumeDto resumeDto, List<EducationInfo> education, List<WorkExperienceInfo> experience);

    void updateResume(ResumeDto resumeDto);

    void deleteResume(int id);

    List<ResumeDto> getAllResumes();
}