package com.pbl.fridgeguard.service;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.domain.port.AlertRepository;
import com.pbl.fridgeguard.domain.port.ReadingRepository;
import com.pbl.fridgeguard.domain.rule.TemperatureRule;
import com.pbl.fridgeguard.service.alert.AlertPublisher;

import java.time.Clock;
import java.util.List;
import java.util.Optional;

public class AlertService {

    // A single spike (e.g. the door was opened) is not a HACCP violation
    static final int VIOLATION_STREAK = 3;

    private final ReadingRepository readings;
    private final AlertRepository alerts;
    private final AlertPublisher publisher;
    private final Clock clock;

    public AlertService(ReadingRepository readings, AlertRepository alerts,
                        AlertPublisher publisher, Clock clock) {
        this.readings = readings;
        this.alerts = alerts;
        this.publisher = publisher;
        this.clock = clock;
    }

    public Optional<Alert> onReading(Appliance appliance, Reading reading) {
        if (alerts.findOpenByApplianceId(appliance.getId()).isPresent()) {
            return Optional.empty();
        }
        if (!hasViolationStreak(appliance)) {
            return Optional.empty();
        }
        Alert alert = alerts.save(Alert.open(appliance.getId(), reading.id(), clock.instant()));
        publisher.publish(alert);
        return Optional.of(alert);
    }

    private boolean hasViolationStreak(Appliance appliance) {
        List<Reading> latest = readings.findLatestByApplianceId(appliance.getId(), VIOLATION_STREAK);
        TemperatureRule rule = appliance.rule();
        return latest.size() == VIOLATION_STREAK
                && latest.stream().allMatch(r -> rule.isViolated(r.celsius()));
    }

    public Alert resolve(long alertId, String correctiveAction) {
        Alert alert = alerts.findById(alertId).orElseThrow(() -> new AlertNotFoundException(alertId));
        return alerts.save(alert.resolve(correctiveAction, clock.instant()));
    }
}