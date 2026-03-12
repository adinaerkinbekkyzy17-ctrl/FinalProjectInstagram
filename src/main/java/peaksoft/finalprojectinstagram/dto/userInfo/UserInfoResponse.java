package peaksoft.finalprojectinstagram.dto.userInfo;

public record UserInfoResponse(
        Long id,
        String fullName,
        String biography,
        String gender,
        String image
) {}

