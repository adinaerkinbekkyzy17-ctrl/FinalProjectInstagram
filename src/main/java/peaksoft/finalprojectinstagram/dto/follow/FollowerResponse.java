package peaksoft.finalprojectinstagram.dto.follow;

public record FollowerResponse(
        Long userId,
        String username,
        String fullName,
        int subscribersCount,
        int subscriptionsCount,
        boolean isFollowing // Кнопка үчүн: "Отменить подписку" же "Подписаться"
) {}