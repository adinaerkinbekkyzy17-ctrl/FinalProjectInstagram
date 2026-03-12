package peaksoft.finalprojectinstagram.dto;

import lombok.Builder;
import peaksoft.finalprojectinstagram.dto.post.PostResponse;

import java.util.List;
// DTO ичиндеги тартипти кара:
public record UserProfileResponse(
        Long userId,         // 1
        String username,     // 2
        String image,        // 3
        String fullName,     // 4
        int subscribers,     // 5
        int subscriptions,   // 6
        List<PostResponse> posts, // 7
        String email         // 8
) {}
