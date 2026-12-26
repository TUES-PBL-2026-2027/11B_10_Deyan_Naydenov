package com.pbl.fridgeguard.domain.port;

import com.pbl.fridgeguard.domain.Alert;

public interface AlertListener {

    void onAlertOpened(Alert alert);
}