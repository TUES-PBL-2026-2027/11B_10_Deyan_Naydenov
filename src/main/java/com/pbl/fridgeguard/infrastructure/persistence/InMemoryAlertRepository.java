package com.pbl.fridgeguard.infrastructure.persistence;

import com.pbl.fridgeguard.domain.Alert;
import com.pbl.fridgeguard.domain.port.AlertRepository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.time.Instant;

public class InMemoryAlertRepository implements AlertRepository {

    private final Map<Long, Alert> store = new LinkedHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Alert save(Alert alert) {
        Alert stored = alert.getId() != null ? alert : alert.withId(nextId.getAndIncrement());
        store.put(stored.getId(), stored);
        return stored;
    }

    @Override
    public Optional<Alert> findById(long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Alert> findOpenByApplianceId(long applianceId) {
        return store.values().stream()
                .filter(a -> a.getApplianceId() == applianceId && a.isOpen())
                .findFirst();
    }

    @Override
    public long countOpenedBetween(long applianceId, Instant from, Instant to) {
        return store.values().stream()
                .filter(a -> a.getApplianceId() == applianceId)
                .filter(a -> !a.getOpenedAt().isBefore(from) && a.getOpenedAt().isBefore(to))
                .count();
    }
}