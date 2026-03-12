package peaksoft.finalprojectinstagram.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.finalprojectinstagram.entity.Post;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findAllByUserIdOrderByCreatedAtDesc(Long userId);

}