package peaksoft.finalprojectinstagram.dto.auth;

import lombok.Getter;
import lombok.Setter;

public record RegisterRequest(
        String username,
        String email,
        String password,
        String phoneNumber // Валидация +996 менен болушу керек
) {}