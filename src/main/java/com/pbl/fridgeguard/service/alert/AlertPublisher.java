package com.pbl.fridgeguard.service.alert;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.domain.port.AlertListener;

import java.util.List;

public class AlertPublisher {

    private final List<AlertListener> listeners;

    public AlertPublisher(List<AlertListener> listeners) {
        this.listeners = List.copyOf(listeners);
    }

    public void publish(Alert alert) {
        listeners.forEach(listener -> listener.onAlertOpened(alert));
    }
}