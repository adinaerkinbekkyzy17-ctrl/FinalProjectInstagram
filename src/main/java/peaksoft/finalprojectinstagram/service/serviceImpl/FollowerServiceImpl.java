package peaksoft.finalprojectinstagram.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import peaksoft.finalprojectinstagram.entity.Follower;
import peaksoft.finalprojectinstagram.entity.User;
import peaksoft.finalprojectinstagram.repository.FollowerRepository;
import peaksoft.finalprojectinstagram.repository.UserRepository;
import peaksoft.finalprojectinstagram.service.FollowerService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FollowerServiceImpl implements FollowerService {

    private final FollowerRepository followerRepository;
    private final UserRepository userRepository;

    @Override
    public List<User> search(String query) {
        return userRepository
                .findAllByUsernameContainingIgnoreCaseOrUserInfo_FullNameContainingIgnoreCase(query, query);
    }

    @Override
    public String subscribe(Long targetUserId) {

        User currentUser = getCurrentUser();

        if (currentUser.getId().equals(targetUserId)) {
            throw new RuntimeException("Өзүңө подписка кылууга болбойт");
        }

        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("User табылган жок"));

        Follower currentFollower = currentUser.getFollower();
        Follower targetFollower = targetUser.getFollower();

        if (currentFollower.getSubscriptions().contains(targetUser)) {

            currentFollower.getSubscriptions().remove(targetUser);
            targetFollower.getSubscribers().remove(currentUser);

            followerRepository.save(currentFollower);
            followerRepository.save(targetFollower);

            return "Подписаться";
        }

        currentFollower.getSubscriptions().add(targetUser);
        targetFollower.getSubscribers().add(currentUser);

        followerRepository.save(currentFollower);
        followerRepository.save(targetFollower);

        return "Отменить подписку";
    }

    @Override
    public List<User> getAllSubscribersByUserId(Long userId) {
        return followerRepository.findByUserId(userId)
                .map(Follower::getSubscribers)
                .orElseThrow(() -> new RuntimeException("Follower табылган жок"));
    }

    @Override
    public List<User> getAllSubscriptionsByUserId(Long userId) {
        return followerRepository.findByUserId(userId)
                .map(Follower::getSubscriptions)
                .orElseThrow(() -> new RuntimeException("Follower табылган жок"));
    }

    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Current user табылган жок"));
    }
}