package peaksoft.finalprojectinstagram.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.finalprojectinstagram.dto.UserProfileResponse;
import peaksoft.finalprojectinstagram.service.UserService;

@RestController
@RequestMapping("/api/users") // Негизги URL дареги
@RequiredArgsConstructor
public class UserApi {

    private final UserService userService;

    // Колдонуучунун профилин көрүү (GET)
    // Мисалы: /api/users/1
    @GetMapping("/{userId}")
    public UserProfileResponse userProfile(@PathVariable Long userId) {
        return userService.userProfile(userId);
    }

    // Колдонуучунун аккаунтун өчүрүү (DELETE)
    // Мисалы: /api/users/1
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return "Колдонуучу ийгиликтүү өчүрүлдү!";
    }
}