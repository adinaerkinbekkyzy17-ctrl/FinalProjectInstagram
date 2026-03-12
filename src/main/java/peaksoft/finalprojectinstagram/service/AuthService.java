package peaksoft.finalprojectinstagram.service;

import peaksoft.finalprojectinstagram.dto.auth.*;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}