package peaksoft.finalprojectinstagram.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.finalprojectinstagram.dto.userInfo.UserInfoRequest;
import peaksoft.finalprojectinstagram.dto.userInfo.UserInfoResponse;
import peaksoft.finalprojectinstagram.service.UserInfoService;

@RestController
@RequestMapping("/api/user-info")
@RequiredArgsConstructor
public class UserInfoApi{

    private final UserInfoService userInfoService;

    // Профиль маалыматын сактоо (Түзүү)
    @PostMapping("/save")
    public UserInfoResponse save(@RequestBody UserInfoRequest request) {
        return userInfoService.saveUserInfo(request);
    }

    // ID боюнча профиль алуу
    @GetMapping("/{userId}")
    public UserInfoResponse findByUserId(@PathVariable Long userId) {
        return userInfoService.findUserInfoByUserId(userId);
    }

    // Профиль маалыматын жаңыртуу
    @PutMapping("/{userId}")
    public String update(@PathVariable Long userId,
                         @RequestBody UserInfoRequest request) {

        userInfoService.update(userId, request);

        return "UserInfo ийгиликтүү жаңыртылды!";
    }

    // Сүрөттү өзгөртүү
    @PatchMapping("/{userId}/image")
    public String changeImage(@PathVariable Long userId,
                              @RequestParam String imageURL) {

        userInfoService.changeImage(userId, imageURL);

        return "Сүрөт ийгиликтүү өзгөртүлдү!";
    }

    @DeleteMapping("/{userId}/image")
    public String deleteImage(@PathVariable Long userId) {

        userInfoService.deleteImage(userId);

        return "Сүрөт ийгиликтүү өчүрүлдү!";
    }
}