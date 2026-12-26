package com.pbl.fridgeguard.service;

import com.pbl.fridgeguard.domain.*;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryAlertRepository;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryApplianceRepository;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryReadingRepository;
import com.pbl.fridgeguard.service.alert.AlertPublisher;
import com.pbl.fridgeguard.support.RecordingAlertListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AlertServiceTest {

    private static final Instant NOW = Instant.parse("2026-12-26T10:00:00Z");
    private static final Clock CLOCK = Clock.fixed(NOW, ZoneOffset.UTC);
    private static final String WARM = "6";
    private static final String NORMAL = "3";

    private final RecordingAlertListener listener = new RecordingAlertListener();
    private final InMemoryReadingRepository readings = new InMemoryReadingRepository();
    private final AlertService alertService = new AlertService(readings, new InMemoryAlertRepository(),
            new AlertPublisher(List.of(listener)), CLOCK);

    private Appliance fridge;
    private Instant time;

    @BeforeEach
    void setUp() {
        fridge = new InMemoryApplianceRepository()
                .save(Appliance.newAppliance("Хладилник 1", "Кухня", ApplianceType.FRIDGE));
        time = NOW.minusSeconds(3600);
    }

    private Optional<Alert> record(String celsius) {
        time = time.plusSeconds(60);
        Reading saved = readings.save(
                new Reading(null, fridge.getId(), new BigDecimal(celsius), time, ReadingSource.SENSOR));
        return alertService.onReading(fridge, saved);
    }

    @Test
    void onReading_singleSpike_noAlert() {
        assertTrue(record(WARM).isEmpty());
    }

    @Test
    void onReading_streakBrokenByNormalReading_noAlert() {
        record(WARM);
        record(WARM);
        record(NORMAL);
        assertTrue(record(WARM).isEmpty());
    }

    @Test
    void onReading_threeConsecutiveViolations_opensAlert() {
        record(WARM);
        record(WARM);
        Optional<Alert> alert = record(WARM);

        assertTrue(alert.isPresent());
        assertEquals(AlertStatus.OPEN, alert.get().getStatus());
        assertEquals(fridge.getId(), alert.get().getApplianceId());
    }

    @Test
    void onReading_alertAlreadyOpen_doesNotOpenSecond() {
        record(WARM);
        record(WARM);
        record(WARM);
        assertTrue(record(WARM).isEmpty());
    }

    @Test
    void onReading_threeConsecutiveViolations_notifiesListeners() {
        record(WARM);
        record(WARM);
        record(WARM);
        assertEquals(1, listener.received().size());
    }

    @Test
    void resolve_unknownAlert_throws() {
        assertThrows(AlertNotFoundException.class, () -> alertService.resolve(99, "Действие"));
    }

    @Test
    void resolve_openAlert_allowsNewAlertLater() {
        record(WARM);
        record(WARM);
        Alert alert = record(WARM).orElseThrow();

        alertService.resolve(alert.getId(), "Затворена врата");

        assertTrue(record(WARM).isPresent());
    }
}