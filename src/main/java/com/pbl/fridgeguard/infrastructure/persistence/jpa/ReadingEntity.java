package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.domain.ReadingSource;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "reading")
public class ReadingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "appliance_id", nullable = false)
    private long applianceId;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal celsius;

    @Column(name = "taken_at", nullable = false)
    private Instant takenAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReadingSource source;

    protected ReadingEntity() {
    }

    static ReadingEntity fromDomain(Reading reading) {
        ReadingEntity entity = new ReadingEntity();
        entity.id = reading.id();
        entity.applianceId = reading.applianceId();
        entity.celsius = reading.celsius();
        entity.takenAt = reading.takenAt();
        entity.source = reading.source();
        return entity;
    }

    Reading toDomain() {
        return new Reading(id, applianceId, celsius, takenAt, source);
    }
}