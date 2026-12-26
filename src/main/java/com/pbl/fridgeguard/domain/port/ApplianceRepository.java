package com.pbl.fridgeguard.domain.port;

import com.pbl.fridgeguard.domain.Appliance;

import java.util.List;
import java.util.Optional;

public interface ApplianceRepository {

    Appliance save(Appliance appliance);

    Optional<Appliance> findById(long id);

    boolean existsByName(String name);

    List<Appliance> findAll();
}