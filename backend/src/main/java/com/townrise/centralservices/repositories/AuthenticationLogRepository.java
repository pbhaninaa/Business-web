package com.townrise.centralservices.repositories;

import com.townrise.centralservices.entities.AuthenticationLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuthenticationLogRepository extends JpaRepository<AuthenticationLog, Long> {

    List<AuthenticationLog> findByUsernameOrderByTimestampDesc(String username);

    List<AuthenticationLog> findBySystemNameOrderByTimestampDesc(String systemName);

    List<AuthenticationLog> findByStatusOrderByTimestampDesc(String status);

    List<AuthenticationLog> findByTimestampBetweenOrderByTimestampDesc(LocalDateTime start, LocalDateTime end);

    @Query("SELECT a FROM AuthenticationLog a WHERE a.username = :username AND a.status = 'FAILED' AND a.timestamp >= :since ORDER BY a.timestamp DESC")
    List<AuthenticationLog> findRecentFailedAttempts(@Param("username") String username,
                                                     @Param("since") LocalDateTime since);

    @Query("SELECT COUNT(a) FROM AuthenticationLog a WHERE a.systemName = :systemName AND a.actionType = 'LOGIN' AND a.status = 'SUCCESS' AND a.timestamp >= :since")
    Long countSuccessfulLoginsBySystem(@Param("systemName") String systemName,
                                       @Param("since") LocalDateTime since);

    void deleteByTimestampBefore(LocalDateTime cutoffDate);
}
