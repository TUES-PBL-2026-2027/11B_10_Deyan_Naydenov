package com.pbl.fridgeguard.infrastructure.notify;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.domain.port.AlertListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConsoleAlertListener implements AlertListener {

    private static final Logger log = LoggerFactory.getLogger(ConsoleAlertListener.class);

    @Override
    public void onAlertOpened(Alert alert) {
        log.warn("HACCP alert #{} opened for appliance {} at {}",
                alert.getId(), alert.getApplianceId(), alert.getOpenedAt());
    }
}