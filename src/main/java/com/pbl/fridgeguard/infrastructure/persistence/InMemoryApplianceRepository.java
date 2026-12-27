package com.pbl.fridgeguard.infrastructure.persistence;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.port.ApplianceRepository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryApplianceRepository implements ApplianceRepository {

    private final Map<Long, Appliance> store = new LinkedHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Appliance save(Appliance appliance) {
        long id = appliance.getId() != null ? appliance.getId() : nextId.getAndIncrement();
        Appliance stored = new Appliance(id, appliance.getName(), appliance.getLocation(), appliance.getType());
        store.put(id, stored);
        return stored;
    }

    @Override
    public Optional<Appliance> findById(long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean existsByName(String name) {
        return store.values().stream().anyMatch(a -> a.getName().equals(name));
    }

    @Override
    public List<Appliance> findAll() {
        return List.copyOf(store.values());
    }
}