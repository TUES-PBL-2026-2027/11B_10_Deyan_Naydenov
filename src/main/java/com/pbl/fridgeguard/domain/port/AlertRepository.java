package com.pbl.fridgeguard.domain.port;

import com.pbl.fridgeguard.domain.Alert;

import java.util.Optional;

public interface AlertRepository {

    Alert save(Alert alert);

    Optional<Alert> findById(long id);

    Optional<Alert> findOpenByApplianceId(long applianceId);
}