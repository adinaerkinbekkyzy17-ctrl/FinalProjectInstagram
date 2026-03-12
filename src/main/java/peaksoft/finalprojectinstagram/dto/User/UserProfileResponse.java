package peaksoft.finalprojectinstagram.dto.User;

import java.util.List;

public record UserProfileResponse(
        Long userId,
        String username,
        String image,
        String fullName,
        int subscribers,
        int subscriptions,
        List<String> posts
) {}