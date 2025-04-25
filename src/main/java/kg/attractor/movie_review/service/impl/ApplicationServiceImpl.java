package kg.attractor.movie_review.service.impl;

import jakarta.transaction.Transactional;
import kg.attractor.movie_review.exceptions.DuplicateApplicationException;
import kg.attractor.movie_review.exceptions.ResumeNotFoundException;
import kg.attractor.movie_review.exceptions.VacancyNotFoundException;
import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.model.Vacancy;
import kg.attractor.movie_review.repositories.RespondedApplicantRepository;
import kg.attractor.movie_review.repositories.ResumeRepository;
import kg.attractor.movie_review.repositories.VacancyRepository;
import kg.attractor.movie_review.service.ApplicationService;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    private final RespondedApplicantRepository applicationRepo;
    private final UserService userService;
    @Lazy
    @Autowired
    private  ResumeService resumeService;
    @Lazy
    @Autowired
    private  VacancyService vacancyService;

    @Override
    @Transactional
    public void applyToVacancy(int resumeId, int vacancyId, String email) {
        User user = userService.getUserEntityByEmail(email);
        Resume resume = resumeService.getResumeEntityById(resumeId);

        if (!resume.getApplicant().getId().equals(user.getId())) {
            throw new SecurityException("Это резюме не принадлежит вам");
        }

        Vacancy vacancy = vacancyService.getVacancyEntityById(vacancyId);

        if (applicationRepo.existsByResumeAndVacancy(resume, vacancy)) {
            throw new IllegalStateException("Вы уже откликались на эту вакансию");
        }

        RespondedApplicant application = new RespondedApplicant();
        application.setResume(resume);
        application.setVacancy(vacancy);
        application.setConfirmation(false);

        applicationRepo.save(application);
    }

    @Transactional
    @Override
    public List<Resume> getUserResumes(String email) {
        User user = userService.getUserEntityByEmail(email);
        return resumeService.getResumeEntitiesByUserId(user.getId());
    }
}
