package com.pbl.fridgeguard.infrastructure.persistence;

import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.domain.port.ReadingRepository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryReadingRepository implements ReadingRepository {

    private final List<Reading> store = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Reading save(Reading reading) {
        Reading stored = reading.id() != null ? reading
                : new Reading(nextId.getAndIncrement(), reading.applianceId(), reading.celsius(),
                reading.takenAt(), reading.source());
        store.add(stored);
        return stored;
    }

    @Override
    public List<Reading> findLatestByApplianceId(long applianceId, int limit) {
        return store.stream()
                .filter(r -> r.applianceId() == applianceId)
                .sorted(Comparator.comparing(Reading::takenAt).reversed())
                .limit(limit)
                .toList();
    }

    @Override
    public List<Reading> findByApplianceIdBetween(long applianceId, Instant from, Instant to) {
        return store.stream()
                .filter(r -> r.applianceId() == applianceId)
                .filter(r -> !r.takenAt().isBefore(from) && r.takenAt().isBefore(to))
                .toList();
    }
}