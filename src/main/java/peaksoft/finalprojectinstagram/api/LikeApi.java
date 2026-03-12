package peaksoft.finalprojectinstagram.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.finalprojectinstagram.dto.like.LikeResponse;
import peaksoft.finalprojectinstagram.service.LikeService;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeApi {

    private final LikeService likeService;

    // Лайк басуу же алып салуу
    @PostMapping("/{postId}")
    public LikeResponse toggleLike(@PathVariable Long postId) {
        return likeService.toggleLike(postId);
    }
}