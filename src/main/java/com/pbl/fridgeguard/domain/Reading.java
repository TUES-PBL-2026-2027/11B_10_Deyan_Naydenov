package com.pbl.fridgeguard.domain;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.Objects;

public record Reading(Long id, long applianceId, BigDecimal celsius,
                      Instant takenAt, ReadingSource source) {

    public static final BigDecimal SENSOR_MIN_C = new BigDecimal("-40");
    public static final BigDecimal SENSOR_MAX_C = new BigDecimal("40");

    public Reading {
        Objects.requireNonNull(celsius, "celsius must not be null");
        Objects.requireNonNull(takenAt, "takenAt must not be null");
        Objects.requireNonNull(source, "source must not be null");
        if (celsius.compareTo(SENSOR_MIN_C) < 0 || celsius.compareTo(SENSOR_MAX_C) > 0) {
            throw new IllegalArgumentException(
                    "celsius must be between " + SENSOR_MIN_C + " and " + SENSOR_MAX_C + ", was " + celsius);
        }
    }

    // Clock is passed in so tests do not depend on the real time
    public static Reading newReading(long applianceId, BigDecimal celsius, Instant takenAt,
                                     ReadingSource source, Clock clock) {
        if (takenAt != null && takenAt.isAfter(clock.instant())) {
            throw new IllegalArgumentException("takenAt must not be in the future");
        }
        return new Reading(null, applianceId, celsius, takenAt, source);
    }
}