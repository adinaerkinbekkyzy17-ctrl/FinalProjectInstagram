package peaksoft.finalprojectinstagram.dto.post;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

public record PostResponse
        (Long id, String title,
         String description,
         String imageURL,
         LocalDateTime createdAt,
         int likesCount) {}