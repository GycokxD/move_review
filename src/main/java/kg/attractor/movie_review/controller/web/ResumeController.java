package kg.attractor.movie_review.controller.web;


import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.ResumeRequest;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.service.CategoryService;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/web/resumes")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;
    private final UserService userService;
    private final CategoryService categoryService;

    @GetMapping
    public String listResumes(Model model, Authentication authentication) {
        model.addAttribute("resumes", resumeService.getAllResumes());
        model.addAttribute("userType",
                userService.determineUserType(userService.getUserByEmail(authentication.getName()).getId()));
        return "resume/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("resumeRequest", new ResumeRequest());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "resume/create";
    }

    @PostMapping("/create")
    public String createResume(
            @Valid @ModelAttribute("resumeRequest") ResumeRequest request,
            BindingResult bindingResult,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        model.addAttribute("categories", categoryService.getAllCategories());

        if (bindingResult.hasErrors()) {
            model.addAttribute("errors", bindingResult.getAllErrors());
            return "resume/create";
        }

        try {
            UserDto user = userService.getUserByEmail(authentication.getName());
            resumeService.createResume(request, user.getId());
            redirectAttributes.addFlashAttribute("success", "Резюме успешно создано!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/web/resumes";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("resume", resumeService.getResumeById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "resume/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateResume(@PathVariable int id, @ModelAttribute ResumeRequest request) {
        resumeService.updateResume(id, request);
        return "redirect:/web/resumes";
    }
}
