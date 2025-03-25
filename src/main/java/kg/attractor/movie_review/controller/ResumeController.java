package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import kg.attractor.movie_review.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("resumes")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public int createResume(@RequestBody Resume resume,
                            @RequestBody List<EducationInfo> education,
                            @RequestBody List<WorkExperienceInfo> experience) {
        return resumeService.createResume(resume, education, experience);
    }

    @PutMapping("{id}")
    public void updateResume(@PathVariable int id, @RequestBody Resume resume) {
        resume.setId(id);
        resumeService.updateResume(resume);
    }

    @DeleteMapping("{id}")
    public void deleteResume(@PathVariable int id) {
        resumeService.deleteResume(id);
    }

    @GetMapping("by-category/{categoryId}")
    public List<Resume> getResumesByCategory(@PathVariable int categoryId) {
        return resumeService.getResumesByCategory(categoryId);
    }

    @GetMapping("by-user/{userId}")
    public List<Resume> getResumesByUserId(@PathVariable int userId) {
        return resumeService.getResumesByUserId(userId);
    }

    @GetMapping("{id}")
    public ResumeDto getResumeById(@PathVariable int id) {
        return resumeService.getResumeById(id);
    }

    @GetMapping
    public List<ResumeDto> getAllResumes() {
        return resumeService.getAllResumes();
    }
}
