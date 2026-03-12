package peaksoft.finalprojectinstagram.dto.auth;

import lombok.Getter;
import lombok.Setter;

public record LoginRequest(
        String emailOrUsername, // Колдонуучу email же username менен кире алат
        String password
) {}