package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataApplianceRepository extends JpaRepository<ApplianceEntity, Long> {

    boolean existsByName(String name);
}