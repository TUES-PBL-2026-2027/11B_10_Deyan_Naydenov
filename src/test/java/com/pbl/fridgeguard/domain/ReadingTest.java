package com.pbl.fridgeguard.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.*;

class ReadingTest {

    private static final Instant NOW = Instant.parse("2026-12-25T10:00:00Z");
    private static final Clock CLOCK = Clock.fixed(NOW, ZoneOffset.UTC);
    private static final long APPLIANCE_ID = 1L;

    private static Reading reading(String celsius, Instant takenAt) {
        return Reading.newReading(APPLIANCE_ID, new BigDecimal(celsius), takenAt,
                ReadingSource.MANUAL, CLOCK);
    }

    @Test
    void create_atLowerBound_isAccepted() {
        assertDoesNotThrow(() -> reading("-40", NOW));
    }

    @Test
    void create_atUpperBound_isAccepted() {
        assertDoesNotThrow(() -> reading("40", NOW));
    }

    @Test
    void create_belowLowerBound_throws() {
        assertThrows(IllegalArgumentException.class, () -> reading("-40.01", NOW));
    }

    @Test
    void create_aboveUpperBound_throws() {
        assertThrows(IllegalArgumentException.class, () -> reading("40.01", NOW));
    }

    @Test
    void create_takenInFuture_throws() {
        assertThrows(IllegalArgumentException.class, () -> reading("3.5", NOW.plusSeconds(1)));
    }

    @Test
    void create_takenNow_isAccepted() {
        Reading reading = reading("3.5", NOW);
        assertEquals(new BigDecimal("3.5"), reading.celsius());
    }
}