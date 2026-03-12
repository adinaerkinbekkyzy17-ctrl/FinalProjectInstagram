package peaksoft.finalprojectinstagram.service;

import peaksoft.finalprojectinstagram.dto.UserProfileResponse;

public interface UserService {

    UserProfileResponse userProfile(Long userId);

    void deleteUser(Long userId);

}