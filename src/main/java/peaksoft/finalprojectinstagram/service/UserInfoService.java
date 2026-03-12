package peaksoft.finalprojectinstagram.service;


import peaksoft.finalprojectinstagram.dto.SimpleResponse;
import peaksoft.finalprojectinstagram.dto.userInfo.UserInfoRequest;
import peaksoft.finalprojectinstagram.dto.userInfo.UserInfoResponse;

public interface UserInfoService {
    UserInfoResponse saveUserInfo(UserInfoRequest request);
    UserInfoResponse findUserInfoByUserId(Long userId);
    UserInfoResponse update(Long userId, UserInfoRequest request);
    void changeImage(Long userId, String imageURL);
    void deleteImage(Long userId);

}