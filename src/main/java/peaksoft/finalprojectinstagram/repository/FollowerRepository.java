package peaksoft.finalprojectinstagram.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.finalprojectinstagram.entity.Follower;

import java.util.Optional;

public interface FollowerRepository extends JpaRepository<Follower, Long> {

    Optional<Follower> findByUserId(Long userId);

}