package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.domain.AlertStatus;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "alert")
public class AlertEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "appliance_id", nullable = false)
    private long applianceId;

    @Column(name = "trigger_reading_id", nullable = false, unique = true)
    private long triggerReadingId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private AlertStatus status;

    @Column(name = "opened_at", nullable = false)
    private Instant openedAt;

    @Column(name = "resolved_at")
    private Instant resolvedAt;

    @Column(name = "corrective_action", columnDefinition = "text")
    private String correctiveAction;

    protected AlertEntity() {
    }

    static AlertEntity fromDomain(Alert alert) {
        AlertEntity entity = new AlertEntity();
        entity.id = alert.getId();
        entity.applianceId = alert.getApplianceId();
        entity.triggerReadingId = alert.getTriggerReadingId();
        entity.status = alert.getStatus();
        entity.openedAt = alert.getOpenedAt();
        entity.resolvedAt = alert.getResolvedAt();
        entity.correctiveAction = alert.getCorrectiveAction();
        return entity;
    }

    Alert toDomain() {
        return new Alert(id, applianceId, triggerReadingId, status, openedAt, resolvedAt, correctiveAction);
    }
}