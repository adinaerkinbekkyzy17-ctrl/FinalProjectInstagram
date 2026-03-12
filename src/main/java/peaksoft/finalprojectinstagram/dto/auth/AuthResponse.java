package peaksoft.finalprojectinstagram.dto.auth;

import lombok.*;
public record AuthResponse(
        Long userId,
        String username,
        String token,
        String message
) {}