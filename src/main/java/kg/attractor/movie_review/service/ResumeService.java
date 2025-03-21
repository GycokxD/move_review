package kg.attractor.movie_review.service;

import kg.attractor.movie_review.model.Resume;

import java.util.List;

public interface ResumeService {
    List<Resume> getResumesByCategory(int categoryId);
    List<Resume> getResumesByUserId(int userId);
}