package kg.attractor.movie_review.service;

import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.dto.ResumeRequest;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;

import java.util.List;

public interface ResumeService {
    List<ResumeDto> getResumesByCategory(int categoryId);

    List<ResumeDto> getResumesByUserId(int userId);

    ResumeDto getResumeById(int id);

    int createResume(ResumeRequest resumeRequest, int applicantId);

    void updateResume(int id, ResumeRequest request, int userId);

    List<ResumeDto> getAllResumes();

    void deleteResume(int id, int userId);

    List<ResumeDto> getResumes(int page, int pageSize);

    int countTotalPages(int pageSize);

    int checkPage(Integer page, int pageSize);

    Resume getResumeEntityById(int id);

    List<Resume> getResumeEntitiesByUserId(int userId);
}