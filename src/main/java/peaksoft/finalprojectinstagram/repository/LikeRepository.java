package peaksoft.finalprojectinstagram.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.finalprojectinstagram.entity.Like;
import peaksoft.finalprojectinstagram.entity.Post;
import peaksoft.finalprojectinstagram.entity.User;

import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {

    Optional<Like> findByUserAndPost(User user, Post post);

}