package peaksoft.finalprojectinstagram.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.finalprojectinstagram.dto.comment.CommentRequest;
import peaksoft.finalprojectinstagram.dto.comment.CommentResponse;
import peaksoft.finalprojectinstagram.entity.Comment;
import peaksoft.finalprojectinstagram.entity.Like;
import peaksoft.finalprojectinstagram.entity.Post;
import peaksoft.finalprojectinstagram.repository.CommentRepository;
import peaksoft.finalprojectinstagram.repository.PostRepository;
import peaksoft.finalprojectinstagram.service.CommentService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    @Override
    @Transactional
    public CommentResponse save(Long postId, CommentRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Пост табылган жок!"));

        Comment comment = new Comment();
        comment.setCommentText(request.commentText());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setPost(post);

        // Тапшырма: Лайк кошо түзүлсүн, саны 0 (false) болуп турсун
        Like like = new Like();
        like.setComment(comment);
        comment.setLike(like);
        commentRepository.save(comment);

        return new CommentResponse(
                comment.getId(),
                comment.getCommentText(),
                comment.getCreatedAt()
        );
    }

    @Override
    public List<CommentResponse> findAllByPostId(Long postId) {
        return commentRepository.findAllByPostId(postId).stream()
                .map(c -> new CommentResponse(c.getId(), c.getCommentText(), c.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteById(Long commentId) {
        // Комментарий өчкөндө лайкы кошо өчүшү үчүн Comment моделинде
        // @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true) болушу керек
        commentRepository.deleteById(commentId);
    }
}