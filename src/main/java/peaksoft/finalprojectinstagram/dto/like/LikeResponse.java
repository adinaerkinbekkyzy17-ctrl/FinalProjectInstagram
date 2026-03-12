package peaksoft.finalprojectinstagram.dto.like;

// Лайктын абалын көрсөтүү үчүн
public record LikeResponse(
        Long id,
        boolean isLike, // true болсо лайк коюлган
        Long userId,
        Long targetId // Post же Comment ID'си
) {}