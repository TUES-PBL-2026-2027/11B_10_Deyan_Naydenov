package com.pbl.fridgeguard.domain;

import java.time.Instant;
import java.util.Objects;

public class Alert {

    private final Long id;
    private final long applianceId;
    private final long triggerReadingId;
    private final AlertStatus status;
    private final Instant openedAt;
    private final Instant resolvedAt;
    private final String correctiveAction;

    public Alert(Long id, long applianceId, long triggerReadingId, AlertStatus status,
                 Instant openedAt, Instant resolvedAt, String correctiveAction) {
        this.id = id;
        this.applianceId = applianceId;
        this.triggerReadingId = triggerReadingId;
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.openedAt = Objects.requireNonNull(openedAt, "openedAt must not be null");
        this.resolvedAt = resolvedAt;
        this.correctiveAction = correctiveAction;
    }

    public static Alert open(long applianceId, long triggerReadingId, Instant openedAt) {
        return new Alert(null, applianceId, triggerReadingId, AlertStatus.OPEN, openedAt, null, null);
    }

    public Alert withId(long newId) {
        return new Alert(newId, applianceId, triggerReadingId, status, openedAt, resolvedAt, correctiveAction);
    }

    public boolean isOpen() {
        return status == AlertStatus.OPEN;
    }

    public Alert resolve(String action, Instant at) {
        if (!isOpen()) {
            throw new IllegalStateException("Alert " + id + " is already resolved");
        }
        // HACCP requires a recorded corrective action before an alert is closed
        if (action == null || action.isBlank()) {
            throw new IllegalArgumentException("correctiveAction must not be blank");
        }
        Objects.requireNonNull(at, "resolvedAt must not be null");
        return new Alert(id, applianceId, triggerReadingId, AlertStatus.RESOLVED, openedAt, at, action.trim());
    }

    public Long getId() { return id; }
    public long getApplianceId() { return applianceId; }
    public long getTriggerReadingId() { return triggerReadingId; }
    public AlertStatus getStatus() { return status; }
    public Instant getOpenedAt() { return openedAt; }
    public Instant getResolvedAt() { return resolvedAt; }
    public String getCorrectiveAction() { return correctiveAction; }
}