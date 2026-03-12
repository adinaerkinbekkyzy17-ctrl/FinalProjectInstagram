package peaksoft.finalprojectinstagram.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.finalprojectinstagram.dto.userInfo.UserInfoRequest;
import peaksoft.finalprojectinstagram.dto.userInfo.UserInfoResponse;
import peaksoft.finalprojectinstagram.entity.User;
import peaksoft.finalprojectinstagram.entity.UserInfo;
import peaksoft.finalprojectinstagram.repository.UserInfoRepository;
import peaksoft.finalprojectinstagram.repository.UserRepository;
import peaksoft.finalprojectinstagram.service.UserInfoService;

@Service
@RequiredArgsConstructor
public class UserInfoServiceImpl implements UserInfoService {

    private final UserInfoRepository userInfoRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserInfoResponse saveUserInfo(UserInfoRequest request) {
        // Мисалы, учурдагы колдонуучуну алуу (SecurityContext)
        Long currentUserId = 1L;
        User user = userRepository.findById(currentUserId).orElseThrow();

        UserInfo userInfo = new UserInfo();
        userInfo.setFullName(request.fullName());
        userInfo.setImage(request.image());
        userInfo.setBiography(request.biography());
        userInfo.setGender(request.gender());
        userInfo.setUser(user);

        userInfoRepository.save(userInfo);
        return mapToResponse(userInfo);
    }

    @Override
    public UserInfoResponse findUserInfoByUserId(Long userId) {
        UserInfo userInfo = userInfoRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("UserInfo табылган жок!"));
        return mapToResponse(userInfo);
    }

    @Override
    @Transactional
    public UserInfoResponse update(Long userId, UserInfoRequest request) {
        UserInfo userInfo = userInfoRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("UserInfo табылган жок!"));

        userInfo.setFullName(request.fullName());
        userInfo.setBiography(request.biography());
        userInfo.setGender(request.gender());

        userInfoRepository.save(userInfo);
        return mapToResponse(userInfo);
    }

    @Override
    @Transactional
    public void changeImage(Long userId, String imageURL) {
        UserInfo userInfo = userInfoRepository.findByUserId(userId)
                .orElseThrow();
        userInfo.setImage(imageURL);
        userInfoRepository.save(userInfo);
    }

    @Override
    @Transactional
    public void deleteImage(Long userId) {
        UserInfo userInfo = userInfoRepository.findByUserId(userId)
                .orElseThrow();
        userInfo.setImage(null);
        userInfoRepository.save(userInfo);
    }

    // DTO'га конвертациялоочу жардамчы метод
    private UserInfoResponse mapToResponse(UserInfo userInfo) {
        return new UserInfoResponse(
                userInfo.getId(),
                userInfo.getFullName(),
                userInfo.getImage(),
                userInfo.getBiography(),
                userInfo.getGender()
        );
    }
}