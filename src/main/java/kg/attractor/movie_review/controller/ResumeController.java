package kg.attractor.movie_review.controller;

import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.model.EducationInfo;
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
    public int createResume(@RequestBody @Valid ResumeDto resumeDto,
                            @RequestBody List<EducationInfo> education,
                            @RequestBody List<WorkExperienceInfo> experience) {
        return resumeService.createResume(resumeDto, education, experience);
    }

    @PutMapping("{id}")
    public void updateResume(@PathVariable Integer id, @RequestBody @Valid ResumeDto resumeDto) {
        resumeDto.setId(id);
        resumeService.updateResume(resumeDto);
    }

    @DeleteMapping("{id}")
    public void deleteResume(@PathVariable Integer id) {
        resumeService.deleteResume(id);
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
