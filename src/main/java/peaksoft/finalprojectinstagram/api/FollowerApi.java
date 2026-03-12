package peaksoft.finalprojectinstagram.api;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.finalprojectinstagram.entity.User;
import peaksoft.finalprojectinstagram.service.FollowerService;

import java.util.List;

@RestController
@RequestMapping("/api/followers")
@RequiredArgsConstructor
public class FollowerApi {

    private final FollowerService followerService;

    @GetMapping("/search")
    public List<User> search(@RequestParam String query) {
        return followerService.search(query);
    }

    @PostMapping("/subscribe/{targetUserId}")
    public String subscribe(@PathVariable Long targetUserId) {
        return followerService.subscribe(targetUserId);
    }

    @GetMapping("/{userId}/subscribers")
    public List<User> getSubscribers(@PathVariable Long userId) {
        return followerService.getAllSubscribersByUserId(userId);
    }

    @GetMapping("/{userId}/subscriptions")
    public List<User> getSubscriptions(@PathVariable Long userId) {
        return followerService.getAllSubscriptionsByUserId(userId);
    }
}