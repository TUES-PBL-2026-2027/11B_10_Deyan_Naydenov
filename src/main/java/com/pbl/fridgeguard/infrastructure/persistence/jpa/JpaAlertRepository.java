package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.domain.AlertStatus;
import com.pbl.fridgeguard.domain.port.AlertRepository;

import java.time.Instant;
import java.util.Optional;

public class JpaAlertRepository implements AlertRepository {

    private final SpringDataAlertRepository jpa;

    public JpaAlertRepository(SpringDataAlertRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Alert save(Alert alert) {
        return jpa.save(AlertEntity.fromDomain(alert)).toDomain();
    }

    @Override
    public Optional<Alert> findById(long id) {
        return jpa.findById(id).map(AlertEntity::toDomain);
    }

    @Override
    public Optional<Alert> findOpenByApplianceId(long applianceId) {
        return jpa.findFirstByApplianceIdAndStatus(applianceId, AlertStatus.OPEN).map(AlertEntity::toDomain);
    }

    @Override
    public long countOpenedBetween(long applianceId, Instant from, Instant to) {
        return jpa.countByApplianceIdAndOpenedAtGreaterThanEqualAndOpenedAtLessThan(applianceId, from, to);
    }
}