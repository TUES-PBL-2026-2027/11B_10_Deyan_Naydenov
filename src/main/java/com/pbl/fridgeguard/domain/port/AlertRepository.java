package com.pbl.fridgeguard.domain.port;

import com.pbl.fridgeguard.domain.Alert;

import java.util.Optional;
import java.time.Instant;

public interface AlertRepository {

    Alert save(Alert alert);

    Optional<Alert> findById(long id);

    Optional<Alert> findOpenByApplianceId(long applianceId);

    long countOpenedBetween(long applianceId, Instant from, Instant to);
}