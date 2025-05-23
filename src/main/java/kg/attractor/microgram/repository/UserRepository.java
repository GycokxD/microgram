package kg.attractor.microgram.repository;

import kg.attractor.microgram.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
    int countByEmail(String email);

    boolean existsByUsername(String username);

    @Query("SELECT u FROM User u WHERE LOWER(u.fullName) LIKE :pattern")
    List<User> findByFullNameContainingIgnoreCase(@Param("pattern") String pattern);

    @Query("SELECT u FROM User u WHERE LOWER(u.username) LIKE :pattern")
    List<User> findByUsernameContainingIgnoreCase(@Param("pattern") String pattern);

    @Query("SELECT u FROM User u WHERE LOWER(u.email) LIKE :pattern")
    List<User> findByEmailContainingIgnoreCase(@Param("pattern") String pattern);

    @Query("SELECT DISTINCT u FROM User u WHERE LOWER(u.fullName) LIKE :pattern OR LOWER(u.username) LIKE :pattern OR LOWER(u.email) LIKE :pattern")
    List<User> findByNameUsernameOrEmailContainingIgnoreCase(@Param("pattern") String pattern);
}
