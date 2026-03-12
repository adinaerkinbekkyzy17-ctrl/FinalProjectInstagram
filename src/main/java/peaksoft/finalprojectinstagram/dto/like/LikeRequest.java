package peaksoft.finalprojectinstagram.dto.like;

import lombok.Getter;
import lombok.Setter;public record LikeRequest(Long postId, Long commentId) {}