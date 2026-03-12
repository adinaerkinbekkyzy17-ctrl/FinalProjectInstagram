package peaksoft.finalprojectinstagram.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.finalprojectinstagram.dto.post.PostRequest;
import peaksoft.finalprojectinstagram.dto.post.PostResponse;
import peaksoft.finalprojectinstagram.service.PostService;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostApi{

    private final PostService postService;

    // Пост кошуу
    @PostMapping("/save")
    public PostResponse save(@RequestBody PostRequest request) {
        return postService.save(request);
    }

    // Колдонуучунун лентасын алуу (подписка болгон адамдардын посттору)
    @GetMapping("/feed")
    public List<PostResponse> getUserFeed() {
        return postService.getUserFeed();
    }

    // ID боюнча постту табуу
    @GetMapping("/{id}")
    public PostResponse findById(@PathVariable Long id) {
        return postService.findById(id);
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody PostRequest request) {
        postService.update(id, request);
        return "Пост ийгиликтүү жаңыртылды!";
    }

    // Постту өчүрүү
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {

        postService.deleteById(id);

        return "Пост ийгиликтүү өчүрүлдү!";
    }
}