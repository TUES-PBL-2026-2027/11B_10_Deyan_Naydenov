package com.pbl.fridgeguard.service;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.ApplianceType;
import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.domain.ReadingSource;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryAlertRepository;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryApplianceRepository;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryReadingRepository;
import com.pbl.fridgeguard.service.alert.AlertPublisher;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReadingServiceTest {

    private static final Instant NOW = Instant.parse("2026-12-26T10:00:00Z");
    private static final Clock CLOCK = Clock.fixed(NOW, ZoneOffset.UTC);

    private final InMemoryApplianceRepository appliances = new InMemoryApplianceRepository();
    private final InMemoryReadingRepository readings = new InMemoryReadingRepository();
    private final AlertService alertService = new AlertService(readings, new InMemoryAlertRepository(),
            new AlertPublisher(List.of()), CLOCK);
    private final ReadingService service = new ReadingService(appliances, readings, alertService, CLOCK);

    @Test
    void record_unknownAppliance_throws() {
        assertThrows(ApplianceNotFoundException.class,
                () -> service.record(99, new BigDecimal("3.5"), NOW, ReadingSource.MANUAL));
    }

    @Test
    void record_knownAppliance_savesWithId() {
        Appliance fridge = appliances.save(Appliance.newAppliance("Хладилник 1", "Кухня", ApplianceType.FRIDGE));
        Reading reading = service.record(fridge.getId(), new BigDecimal("3.5"), NOW, ReadingSource.MANUAL);
        assertNotNull(reading.id());
    }
}