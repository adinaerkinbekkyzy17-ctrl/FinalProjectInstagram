package peaksoft.finalprojectinstagram.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.finalprojectinstagram.dto.UserProfileResponse;
import peaksoft.finalprojectinstagram.dto.post.PostResponse;
import peaksoft.finalprojectinstagram.entity.Post;
import peaksoft.finalprojectinstagram.entity.User;
import peaksoft.finalprojectinstagram.repository.UserRepository;
import peaksoft.finalprojectinstagram.service.UserService;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserProfileResponse userProfile(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Колдонуучу табылган жок!"));

        List<PostResponse> userPosts = user.getPosts().stream()
                .sorted(Comparator.comparing(Post::getCreatedAt).reversed())
                .map(p -> new PostResponse(
                        p.getId(),
                        p.getTitle(),
                        p.getDescription(),
                        p.getImage() != null ? p.getImage().getImageURL() : null,
                        p.getCreatedAt(),
                        p.getLikes() != null ? p.getLikes().size() : 0
                ))
                .toList();

        int subscribers = user.getFollower() != null
                ? user.getFollower().getSubscribers().size()
                : 0;

        int subscriptions = user.getFollower() != null
                ? user.getFollower().getSubscriptions().size()
                : 0;

        String image = user.getUserInfo() != null
                ? user.getUserInfo().getImage()
                : null;

        String fullName = user.getUserInfo() != null
                ? user.getUserInfo().getFullName()
                : null;

        return new UserProfileResponse(
                user.getId(),
                user.getUsername(),
                image,
                fullName,
                subscribers,
                subscriptions,
                userPosts,
                user.getEmail()
        );
    }
    @Override
    @Transactional
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("Өчүрө турган колдонуучу табылган жок!");
        }
        userRepository.deleteById(userId);
    }
}