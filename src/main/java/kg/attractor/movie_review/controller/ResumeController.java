package kg.attractor.movie_review.controller;

import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.dto.ResumeRequest;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("restResumes")
@RequestMapping("api/resumes")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;
    private final UserService userService;

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    public int createResume(@RequestBody @Valid ResumeRequest resumeRequest,
                            Authentication authentication) {
        UserDto user = userService.getUserByEmail(authentication.getName());
        return resumeService.createResume(resumeRequest, user.getId());
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateResume(@PathVariable Integer id,
                             @RequestBody @Valid ResumeRequest request,
                             Authentication authentication) {
        UserDto user = userService.getUserByEmail(authentication.getName());
        resumeService.updateResume(id, request, user.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteResume(@PathVariable Integer id,
                             Authentication authentication) {
        UserDto user = userService.getUserByEmail(authentication.getName());
        resumeService.deleteResume(id, user.getId());
    }

    @GetMapping("by-category/{categoryId}")
    public List<ResumeDto> getResumesByCategory(@PathVariable Integer categoryId) {
        return resumeService.getResumesByCategory(categoryId);
    }

    @GetMapping("by-user/{userId}")
    public List<ResumeDto> getResumesByUserId(@PathVariable Integer userId) {
        return resumeService.getResumesByUserId(userId);
    }

    @GetMapping("{id}")
    public ResumeDto getResumeById(@PathVariable Integer id) {
        return resumeService.getResumeById(id);
    }

    @GetMapping
    public List<ResumeDto> getAllResumes() {
        return resumeService.getAllResumes();
    }
}
