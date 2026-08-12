package com.townrise.centralservices.repositories;

import com.townrise.centralservices.entities.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {

    List<EmailLog> findBySystemNameOrderByTimestampDesc(String systemName);

    List<EmailLog> findByToEmailOrderByTimestampDesc(String toEmail);

    List<EmailLog> findByStatusOrderByTimestampDesc(String status);

    List<EmailLog> findByTimestampBetweenOrderByTimestampDesc(LocalDateTime start, LocalDateTime end);

    @Query("SELECT e FROM EmailLog e WHERE e.systemName = :systemName AND e.status = :status ORDER BY e.timestamp DESC")
    List<EmailLog> findBySystemAndStatus(@Param("systemName") String systemName,
                                         @Param("status") String status);

    @Query("SELECT COUNT(e) FROM EmailLog e WHERE e.systemName = :systemName AND e.status = 'SUCCESS' AND e.timestamp >= :since")
    Long countSuccessfulEmailsBySystem(@Param("systemName") String systemName,
                                       @Param("since") LocalDateTime since);

    void deleteByTimestampBefore(LocalDateTime cutoffDate);
}
