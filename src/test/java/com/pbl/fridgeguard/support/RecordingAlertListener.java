package com.pbl.fridgeguard.support;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.domain.port.AlertListener;

import java.util.ArrayList;
import java.util.List;

public class RecordingAlertListener implements AlertListener {

    private final List<Alert> received = new ArrayList<>();

    @Override
    public void onAlertOpened(Alert alert) {
        received.add(alert);
    }

    public List<Alert> received() {
        return List.copyOf(received);
    }
}