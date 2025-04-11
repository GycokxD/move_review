package kg.attractor.movie_review.controller.web;


import kg.attractor.movie_review.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/resumes")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;

    @GetMapping
    public String listResumes(Model model) {
        model.addAttribute("resumes", resumeService.getAllResumes());
        return "resume/list";
    }

    @GetMapping("/create")
    public String createResume(Model model) {
        //Доделаю позже
        return "resume/create";
    }
}
