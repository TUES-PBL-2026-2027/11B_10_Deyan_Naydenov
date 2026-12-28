package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import com.pbl.fridgeguard.domain.AlertStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface SpringDataAlertRepository extends JpaRepository<AlertEntity, Long> {

    Optional<AlertEntity> findFirstByApplianceIdAndStatus(long applianceId, AlertStatus status);

    long countByApplianceIdAndOpenedAtGreaterThanEqualAndOpenedAtLessThan(
            long applianceId, Instant from, Instant to);
}