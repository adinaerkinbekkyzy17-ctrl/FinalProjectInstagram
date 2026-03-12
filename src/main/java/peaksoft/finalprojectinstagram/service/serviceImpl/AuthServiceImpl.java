package peaksoft.finalprojectinstagram.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.finalprojectinstagram.config.jwt.JwtService;
import peaksoft.finalprojectinstagram.dto.auth.*;
import peaksoft.finalprojectinstagram.enams.Role;
import peaksoft.finalprojectinstagram.entity.Follower;
import peaksoft.finalprojectinstagram.entity.User;
import peaksoft.finalprojectinstagram.repository.*;
import peaksoft.finalprojectinstagram.service.AuthService;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final FollowerRepository followerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Бул email менен колдонуучу бар!");
        }

        if (userRepository.existsByUsername(request.username())) {
            throw new RuntimeException("Бул username менен колдонуучу бар!");
        }

        if (!request.phoneNumber().startsWith("+996")) {
            throw new RuntimeException("Телефон номери +996 менен башталышы керек!");
        }

        User user = new User();

        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setPhoneNumber(request.phoneNumber());
        user.setRole(Role.USER);

        userRepository.save(user);

        Follower follower = new Follower();
        follower.setUser(user);
        follower.setSubscribers(new ArrayList<>());
        follower.setSubscriptions(new ArrayList<>());
        followerRepository.save(follower);

        String token = jwtService.generateToken(user);

        return new AuthResponse(
                user.getId(),
                user.getUsername(),
                "",
                "Регистрация ийгиликтүү аяктады"
        );
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.emailOrUsername())
                .orElseGet(() -> userRepository
                        .findByUsername(request.emailOrUsername())
                        .orElseThrow(() ->
                                new RuntimeException("Колдонуучу табылган жок!")));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Сырсөз туура эмес!");
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(
                user.getId(),
                user.getUsername(),
                token,
                "Ийгиликтүү кирдиңиз"
        );
    }
}