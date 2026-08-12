package com.townrise.centralservices.repositories;

import com.townrise.centralservices.entities.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findBySystemNameOrderByTimestampDesc(String systemName);

    List<AuditLog> findByUsernameOrderByTimestampDesc(String username);

    List<AuditLog> findByActionTypeOrderByTimestampDesc(String actionType);

    List<AuditLog> findByTimestampBetweenOrderByTimestampDesc(LocalDateTime start, LocalDateTime end);

    @Query("SELECT a FROM AuditLog a WHERE a.systemName = :systemName AND a.timestamp BETWEEN :start AND :end ORDER BY a.timestamp DESC")
    List<AuditLog> findBySystemAndDateRange(@Param("systemName") String systemName,
                                            @Param("start") LocalDateTime start,
                                            @Param("end") LocalDateTime end);

    void deleteByTimestampBefore(LocalDateTime cutoffDate);
}
