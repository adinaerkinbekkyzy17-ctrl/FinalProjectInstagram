package peaksoft.finalprojectinstagram.dto.User;

public record UserSignUpRequest
        (String username,
         String email,
         String password,
         String phoneNumber) {}