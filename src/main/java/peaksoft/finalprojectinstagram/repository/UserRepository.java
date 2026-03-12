package peaksoft.finalprojectinstagram.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.finalprojectinstagram.entity.User;

import java.util.List;
import java.util.Optional;



    public interface UserRepository extends JpaRepository<User, Long> {

        Optional<User> findByEmail(String email);

        Optional<User> findByUsername(String username);

        boolean existsByEmail(String email);

        boolean existsByUsername(String username);

        List<User> findAllByUsernameContainingIgnoreCaseOrUserInfo_FullNameContainingIgnoreCase(String username, String fullName);

    }
