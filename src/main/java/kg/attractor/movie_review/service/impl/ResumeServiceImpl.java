package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.ResumeDao;
import kg.attractor.movie_review.exceptions.ResumeNotFoundException;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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
}