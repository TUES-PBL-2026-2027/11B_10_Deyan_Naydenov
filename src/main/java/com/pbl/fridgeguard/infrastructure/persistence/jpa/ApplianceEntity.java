package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.ApplianceType;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "appliance")
public class ApplianceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplianceType type;

    // Filled by the database default now()
    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private Instant createdAt;

    protected ApplianceEntity() {
    }

    static ApplianceEntity fromDomain(Appliance appliance) {
        ApplianceEntity entity = new ApplianceEntity();
        entity.id = appliance.getId();
        entity.name = appliance.getName();
        entity.location = appliance.getLocation();
        entity.type = appliance.getType();
        return entity;
    }

    Appliance toDomain() {
        return new Appliance(id, name, location, type);
    }
}