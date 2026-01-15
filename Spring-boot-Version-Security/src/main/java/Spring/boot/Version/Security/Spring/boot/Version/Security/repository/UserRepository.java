package Spring.boot.Version.Security.Spring.boot.Version.Security.repository;

import Spring.boot.Version.Security.Spring.boot.Version.Security.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String username);
}
