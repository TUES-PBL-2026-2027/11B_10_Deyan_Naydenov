package com.pbl.fridgeguard.service;

import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.domain.ReadingSource;
import com.pbl.fridgeguard.domain.port.ApplianceRepository;
import com.pbl.fridgeguard.domain.port.ReadingRepository;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;

public class ReadingService {

    private final ApplianceRepository appliances;
    private final ReadingRepository readings;
    private final Clock clock;

    public ReadingService(ApplianceRepository appliances, ReadingRepository readings, Clock clock) {
        this.appliances = appliances;
        this.readings = readings;
        this.clock = clock;
    }

    public Reading record(long applianceId, BigDecimal celsius, Instant takenAt, ReadingSource source) {
        if (appliances.findById(applianceId).isEmpty()) {
            throw new ApplianceNotFoundException(applianceId);
        }
        Reading reading = Reading.newReading(applianceId, celsius, takenAt, source, clock);
        return readings.save(reading);
    }
}