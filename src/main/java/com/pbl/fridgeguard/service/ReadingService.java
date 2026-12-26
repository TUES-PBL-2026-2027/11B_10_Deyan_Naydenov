package com.pbl.fridgeguard.service;

import com.pbl.fridgeguard.domain.Appliance;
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
    private final AlertService alertService;
    private final Clock clock;

    public ReadingService(ApplianceRepository appliances, ReadingRepository readings,
                          AlertService alertService, Clock clock) {
        this.appliances = appliances;
        this.readings = readings;
        this.alertService = alertService;
        this.clock = clock;
    }

    public Reading record(long applianceId, BigDecimal celsius, Instant takenAt, ReadingSource source) {
        Appliance appliance = appliances.findById(applianceId)
                .orElseThrow(() -> new ApplianceNotFoundException(applianceId));
        Reading saved = readings.save(Reading.newReading(applianceId, celsius, takenAt, source, clock));
        alertService.onReading(appliance, saved);
        return saved;
    }
}