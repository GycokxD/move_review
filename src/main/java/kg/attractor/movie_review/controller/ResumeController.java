package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.model.Resume;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("resumes")
public class ResumeController {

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
}
