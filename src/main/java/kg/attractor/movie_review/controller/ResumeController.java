package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.model.Resume;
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
    public HttpStatus createResume(@RequestBody Resume resume) {
        //TODO creating resume
        return HttpStatus.CREATED;
    }

    @PutMapping("{resumeId}")
    public HttpStatus changeResume(@PathVariable("resumeId") String resumeId, @RequestBody Resume resume) {
        //TODO changing resume
        return HttpStatus.OK;
    }

    @DeleteMapping("{resumeId}")
    public HttpStatus deleteResume(@PathVariable("resumeId") String resumeId) {
        //TODO deleting resume
        return HttpStatus.OK;
    }

    @GetMapping("by-category/{categoryId}")
    public List<Resume> getResumesByCategory(@PathVariable int categoryId) {
        return resumeService.getResumesByCategory(categoryId);
    }

    @GetMapping("by-user/{userId}")
    public List<Resume> getResumesByUserId(@PathVariable int userId) {
        return resumeService.getResumesByUserId(userId);
    }
}
