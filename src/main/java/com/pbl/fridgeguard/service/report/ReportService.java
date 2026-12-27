package com.pbl.fridgeguard.service.report;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.domain.port.AlertRepository;
import com.pbl.fridgeguard.domain.port.ApplianceRepository;
import com.pbl.fridgeguard.domain.port.ReadingRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.List;

public class ReportService {

    private static final int AVERAGE_SCALE = 2;

    private final ApplianceRepository appliances;
    private final ReadingRepository readings;
    private final AlertRepository alerts;
    private final ZoneId zone;

    public ReportService(ApplianceRepository appliances, ReadingRepository readings,
                         AlertRepository alerts, ZoneId zone) {
        this.appliances = appliances;
        this.readings = readings;
        this.alerts = alerts;
        this.zone = zone;
    }

    public List<ApplianceDailySummary> daily(LocalDate date) {
        Instant from = date.atStartOfDay(zone).toInstant();
        Instant to = date.plusDays(1).atStartOfDay(zone).toInstant();
        return appliances.findAll().stream()
                .map(appliance -> summarize(appliance, from, to))
                .toList();
    }

    private ApplianceDailySummary summarize(Appliance appliance, Instant from, Instant to) {
        List<BigDecimal> temperatures = readings.findByApplianceIdBetween(appliance.getId(), from, to)
                .stream()
                .map(Reading::celsius)
                .toList();
        long alertCount = alerts.countOpenedBetween(appliance.getId(), from, to);

        if (temperatures.isEmpty()) {
            return ApplianceDailySummary.missingData(appliance.getId(), appliance.getName(), alertCount);
        }
        return new ApplianceDailySummary(appliance.getId(), appliance.getName(),
                temperatures.stream().min(Comparator.naturalOrder()).orElseThrow(),
                temperatures.stream().max(Comparator.naturalOrder()).orElseThrow(),
                average(temperatures),
                temperatures.size(), alertCount, false);
    }

    private static BigDecimal average(List<BigDecimal> values) {
        BigDecimal sum = values.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(values.size()), AVERAGE_SCALE, RoundingMode.HALF_UP);
    }
}