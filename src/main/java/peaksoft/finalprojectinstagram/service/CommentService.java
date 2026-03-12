package peaksoft.finalprojectinstagram.service;





import peaksoft.finalprojectinstagram.dto.SimpleResponse;
import peaksoft.finalprojectinstagram.dto.comment.CommentRequest;
import peaksoft.finalprojectinstagram.dto.comment.CommentResponse;

import java.util.List;

public interface CommentService {
    CommentResponse save(Long postId, CommentRequest request);
    List<CommentResponse> findAllByPostId(Long postId);
    void deleteById(Long commentId);
}