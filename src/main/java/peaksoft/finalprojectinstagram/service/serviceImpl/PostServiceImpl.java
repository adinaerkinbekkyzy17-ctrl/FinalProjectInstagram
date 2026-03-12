package peaksoft.finalprojectinstagram.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import peaksoft.finalprojectinstagram.dto.post.PostRequest;
import peaksoft.finalprojectinstagram.dto.post.PostResponse;
import peaksoft.finalprojectinstagram.entity.*;
import peaksoft.finalprojectinstagram.repository.*;
import peaksoft.finalprojectinstagram.service.PostService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public PostResponse save(PostRequest request) {
        // Тапшырма: Пост сүрөтсүз сакталбасын
        if (request.image() == null || request.image().isEmpty()) {
            throw new RuntimeException("Пост сүрөтсүз сакталбайт!");
        }

        Post post = new Post();
        post.setTitle(request.title());
        post.setDescription(request.description());
        post.setCreatedAt(LocalDateTime.now());

        // Сүрөттү сактоо (өзүңдүн Image моделиңди импортто!)
        Image image = new Image();
        image.setImageURL(request.image());
        image.setPost(post);
        post.setImage(image);

        // Тапшырма: Лайк кошо түзүлсүн, саны 0 (false) болуп турсун
        // Like моделинде likeCount = 0 же Like объектиси жок болсо, аны 0 деп эсептейбиз
        post.setLikes(new ArrayList<>());

        postRepository.save(post);

        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getDescription(),
                image.getImageURL(),
                post.getCreatedAt(),
                0 // Лайктын саны 0
        );
    }

    @Override
    public List<PostResponse> getUserFeed() {
        // Учурдагы колдонуучуну алуу (SecurityContext же Authentication колдонуу керек)
        Long currentUserId = 1L;
        User user = userRepository.findById(currentUserId).orElseThrow();

        List<Post> feed = new ArrayList<>(user.getPosts());
        user.getFollower().getSubscriptions().forEach(sub -> feed.addAll(sub.getPosts()));

        // Акыркы кирген пост биринчи чыгышы керек
        return feed.stream()
                .sorted(Comparator.comparing(Post::getCreatedAt).reversed())
                .map(p -> new PostResponse(
                        p.getId(),
                        p.getTitle(),
                        p.getDescription(),
                        p.getImage().getImageURL(),
                        p.getCreatedAt(),
                        p.getLikes() != null ? p.getLikes().size() : 0
                ))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void update(Long id, PostRequest request) {
        Post post = postRepository.findById(id).orElseThrow();
        // Тапшырма: title жана description эле өзгөрсүн
        post.setTitle(request.title());
        post.setDescription(request.description());
        postRepository.save(post);
    }

    @Override
    public PostResponse findById(Long id) {
        Post post = postRepository.findById(id).orElseThrow();
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getDescription(),
                post.getImage().getImageURL(),
                post.getCreatedAt(),
                post.getLikes() != null ? post.getLikes().size() : 0
        );
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        postRepository.deleteById(id);
    }
}