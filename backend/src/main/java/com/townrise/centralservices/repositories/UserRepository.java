package com.townrise.centralservices.repositories;

import com.townrise.centralservices.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Optional<User> findByUsernameOrEmail(String username, String email);

    List<User> findBySystemName(String systemName);

    List<User> findBySystemNameAndStatus(String systemName, String status);

    @Query("SELECT u FROM User u WHERE u.systemName = :systemName AND u.email = :email")
    Optional<User> findBySystemNameAndEmail(@Param("systemName") String systemName,
                                           @Param("email") String email);

    @Query("SELECT u FROM User u WHERE u.systemName = :systemName AND u.username = :username")
    Optional<User> findBySystemNameAndUsername(@Param("systemName") String systemName,
                                               @Param("username") String username);

    @Query("SELECT u FROM User u WHERE u.systemName = :systemName AND (u.username = :identifier OR u.email = :identifier)")
    Optional<User> findBySystemNameAndUsernameOrEmail(@Param("systemName") String systemName,
                                                      @Param("identifier") String identifier);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsBySystemNameAndEmail(String systemName, String email);

    boolean existsBySystemNameAndUsername(String systemName, String username);

    @Query("SELECT COUNT(u) FROM User u WHERE u.systemName = :systemName AND u.status = :status")
    Long countBySystemNameAndStatus(@Param("systemName") String systemName,
                                    @Param("status") String status);

    @Query("SELECT u FROM User u WHERE u.status = :status AND u.lastLoginAt < :since")
    List<User> findInactiveUsers(@Param("status") String status,
                                 @Param("since") LocalDateTime since);

    @Query("SELECT u FROM User u WHERE u.systemName = :systemName AND " +
           "(LOWER(u.username) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.lastName) LIKE LOWER(CONCAT('%', :search, '%')))")
    List<User> searchUsers(@Param("systemName") String systemName,
                          @Param("search") String search);

    void deleteByDeletedAtBefore(LocalDateTime cutoffDate);
}
