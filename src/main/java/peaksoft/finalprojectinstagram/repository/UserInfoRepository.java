package peaksoft.finalprojectinstagram.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.finalprojectinstagram.entity.UserInfo;

import java.util.Optional;

public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {

    Optional<UserInfo> findByUserId(Long userId);

}