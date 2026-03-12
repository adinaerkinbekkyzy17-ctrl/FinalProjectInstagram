package peaksoft.finalprojectinstagram.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.finalprojectinstagram.dto.comment.CommentRequest;
import peaksoft.finalprojectinstagram.dto.comment.CommentResponse;
import peaksoft.finalprojectinstagram.service.CommentService;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentApi {

    private final CommentService commentService;

    // Постко комментарий кошуу
    @PostMapping("/{postId}")
    public CommentResponse save(@PathVariable Long postId,
                                @RequestBody CommentRequest request) {

        return commentService.save(postId, request);
    }

    // Белгилүү посттун бардык комментарийлерин алуу
    @GetMapping("/{postId}")
    public List<CommentResponse> findAllByPostId(@PathVariable Long postId) {

        return commentService.findAllByPostId(postId);
    }

    // Комментарийди өчүрүү
    @DeleteMapping("/{commentId}")
    public String deleteById(@PathVariable Long commentId) {

        commentService.deleteById(commentId);

        return "Комментарий ийгиликтүү өчүрүлдү!";
    }
}