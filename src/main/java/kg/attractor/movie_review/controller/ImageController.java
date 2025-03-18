package kg.attractor.movie_review.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("images")
public class ImageController {
    private final ImageService;

    @GetMapping("{imageId}")
    public void getImage (@PathVariable String imageId) {
        imageService
    }
}
