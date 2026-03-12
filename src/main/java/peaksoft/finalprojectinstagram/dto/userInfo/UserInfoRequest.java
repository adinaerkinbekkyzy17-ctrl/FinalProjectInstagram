package peaksoft.finalprojectinstagram.dto.userInfo;
public record UserInfoRequest(
        String fullName,
        String biography,
        String gender,
        String image
) {}