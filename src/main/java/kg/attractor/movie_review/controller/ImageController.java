package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.util.FileUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/images")
@RequiredArgsConstructor
public class ImageController {
    private final FileUtil fileUtil;

    @GetMapping("/avatars/{filename}")
    public ResponseEntity<?> getAvatar(@PathVariable String filename) {
        try {
            return fileUtil.getAvatar(filename);
        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}