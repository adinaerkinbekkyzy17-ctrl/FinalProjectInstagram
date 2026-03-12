package peaksoft.finalprojectinstagram.dto.comment;

import java.time.LocalDateTime;

public record CommentResponse
        (Long id,
         String commentText,

         LocalDateTime createdAt) {}