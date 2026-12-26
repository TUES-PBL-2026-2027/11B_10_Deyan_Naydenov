package com.pbl.fridgeguard.service.alert;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.support.RecordingAlertListener;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlertPublisherTest {

    @Test
    void publish_twoListeners_bothReceiveAlert() {
        RecordingAlertListener first = new RecordingAlertListener();
        RecordingAlertListener second = new RecordingAlertListener();
        AlertPublisher publisher = new AlertPublisher(List.of(first, second));
        Alert alert = Alert.open(1L, 1L, Instant.parse("2026-12-26T10:00:00Z")).withId(1L);

        publisher.publish(alert);

        assertEquals(List.of(alert), first.received());
        assertEquals(List.of(alert), second.received());
    }
}