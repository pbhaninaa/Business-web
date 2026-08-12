package com.townrise.centralservices.repositories;

import com.townrise.centralservices.entities.PaymentLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentLogRepository extends JpaRepository<PaymentLog, Long> {

    Optional<PaymentLog> findByTransactionId(String transactionId);

    List<PaymentLog> findBySystemNameOrderByTimestampDesc(String systemName);

    List<PaymentLog> findByStatusOrderByTimestampDesc(String status);

    List<PaymentLog> findByUserEmailOrderByTimestampDesc(String userEmail);

    List<PaymentLog> findByTimestampBetweenOrderByTimestampDesc(LocalDateTime start, LocalDateTime end);

    @Query("SELECT SUM(p.amount) FROM PaymentLog p WHERE p.systemName = :systemName AND p.status = 'SUCCESS' AND p.timestamp >= :since")
    BigDecimal sumSuccessfulPaymentsBySystem(@Param("systemName") String systemName,
                                             @Param("since") LocalDateTime since);

    @Query("SELECT COUNT(p) FROM PaymentLog p WHERE p.systemName = :systemName AND p.status = :status AND p.timestamp >= :since")
    Long countPaymentsBySystemAndStatus(@Param("systemName") String systemName,
                                        @Param("status") String status,
                                        @Param("since") LocalDateTime since);

    void deleteByTimestampBefore(LocalDateTime cutoffDate);
}
