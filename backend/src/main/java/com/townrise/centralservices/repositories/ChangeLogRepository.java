package com.townrise.centralservices.repositories;

import com.townrise.centralservices.entities.ChangeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ChangeLogRepository extends JpaRepository<ChangeLog, Long> {

    List<ChangeLog> findByEntityTypeOrderByTimestampDesc(String entityType);

    List<ChangeLog> findByEntityTypeAndEntityIdOrderByTimestampDesc(String entityType, String entityId);

    List<ChangeLog> findByChangedByOrderByTimestampDesc(String changedBy);

    List<ChangeLog> findByTimestampBetweenOrderByTimestampDesc(LocalDateTime start, LocalDateTime end);

    @Query("SELECT c FROM ChangeLog c WHERE c.entityType = :entityType AND c.entityId = :entityId ORDER BY c.timestamp DESC")
    List<ChangeLog> findEntityHistory(@Param("entityType") String entityType,
                                      @Param("entityId") String entityId);

    void deleteByTimestampBefore(LocalDateTime cutoffDate);
}
