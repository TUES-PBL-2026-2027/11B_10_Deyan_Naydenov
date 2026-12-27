package com.pbl.fridgeguard.service.report;

import com.pbl.fridgeguard.domain.*;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryAlertRepository;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryApplianceRepository;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryReadingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReportServiceTest {

    private static final LocalDate DAY = LocalDate.of(2026, 12, 27);

    private final InMemoryApplianceRepository appliances = new InMemoryApplianceRepository();
    private final InMemoryReadingRepository readings = new InMemoryReadingRepository();
    private final InMemoryAlertRepository alerts = new InMemoryAlertRepository();
    private final ReportService service = new ReportService(appliances, readings, alerts, ZoneOffset.UTC);

    private Appliance fridge;

    @BeforeEach
    void setUp() {
        fridge = appliances.save(Appliance.newAppliance("Хладилник 1", "Кухня", ApplianceType.FRIDGE));
    }

    private void reading(String celsius, String time) {
        readings.save(new Reading(null, fridge.getId(), new BigDecimal(celsius),
                Instant.parse(time), ReadingSource.SENSOR));
    }

    @Test
    void daily_threeReadings_computesMinMaxAverage() {
        reading("2", "2026-12-27T08:00:00Z");
        reading("3", "2026-12-27T12:00:00Z");
        reading("4", "2026-12-27T16:00:00Z");

        ApplianceDailySummary summary = service.daily(DAY).get(0);

        assertEquals(new BigDecimal("2"), summary.minCelsius());
        assertEquals(new BigDecimal("4"), summary.maxCelsius());
        assertEquals(new BigDecimal("3.00"), summary.avgCelsius());
        assertEquals(3, summary.readingCount());
        assertFalse(summary.missingData());
    }

    @Test
    void daily_readingOnNextDay_isExcluded() {
        reading("3", "2026-12-27T23:59:00Z");
        reading("9", "2026-12-28T00:00:00Z");

        assertEquals(1, service.daily(DAY).get(0).readingCount());
    }

    @Test
    void daily_noReadings_marksMissingData() {
        List<ApplianceDailySummary> report = service.daily(DAY);
        assertTrue(report.get(0).missingData());
    }

    @Test
    void daily_alertOpenedThatDay_isCounted() {
        alerts.save(Alert.open(fridge.getId(), 1L, Instant.parse("2026-12-27T10:00:00Z")));
        assertEquals(1, service.daily(DAY).get(0).alertCount());
    }
}