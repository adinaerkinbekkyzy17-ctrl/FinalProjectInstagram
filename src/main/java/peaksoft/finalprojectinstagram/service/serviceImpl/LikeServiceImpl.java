package peaksoft.finalprojectinstagram.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.finalprojectinstagram.dto.like.LikeResponse;
import peaksoft.finalprojectinstagram.entity.Like;
import peaksoft.finalprojectinstagram.entity.Post;
import peaksoft.finalprojectinstagram.entity.User;
import peaksoft.finalprojectinstagram.repository.LikeRepository;
import peaksoft.finalprojectinstagram.repository.PostRepository;
import peaksoft.finalprojectinstagram.repository.UserRepository;
import peaksoft.finalprojectinstagram.service.LikeService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService {

    private final LikeRepository likeRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public LikeResponse toggleLike(Long postId) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        User currentUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User табылган жок"));

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post табылган жок"));

        Optional<Like> existingLike =
                likeRepository.findByUserAndPost(currentUser, post);

        if (existingLike.isPresent()) {

            likeRepository.delete(existingLike.get());

            return new LikeResponse(
                    null,
                    false,
                    currentUser.getId(),
                    postId
            );
        }

        Like newLike = new Like();
        newLike.setUser(currentUser);
        newLike.setPost(post);

        Like saved = likeRepository.save(newLike);

        return new LikeResponse(
                saved.getId(),
                true,
                currentUser.getId(),
                postId
        );
    }
}