package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.port.ApplianceRepository;

import java.util.List;
import java.util.Optional;

public class JpaApplianceRepository implements ApplianceRepository {

    private final SpringDataApplianceRepository jpa;

    public JpaApplianceRepository(SpringDataApplianceRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Appliance save(Appliance appliance) {
        return jpa.save(ApplianceEntity.fromDomain(appliance)).toDomain();
    }

    @Override
    public Optional<Appliance> findById(long id) {
        return jpa.findById(id).map(ApplianceEntity::toDomain);
    }

    @Override
    public boolean existsByName(String name) {
        return jpa.existsByName(name);
    }

    @Override
    public List<Appliance> findAll() {
        return jpa.findAll().stream().map(ApplianceEntity::toDomain).toList();
    }
}