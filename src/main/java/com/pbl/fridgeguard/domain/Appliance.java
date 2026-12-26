package com.pbl.fridgeguard.domain;

import java.util.Objects;
import com.pbl.fridgeguard.domain.rule.RuleFactory;
import com.pbl.fridgeguard.domain.rule.TemperatureRule;

public class Appliance {

    // Matches VARCHAR(100) in schema.sql
    private static final int MAX_TEXT_LENGTH = 100;

    private final Long id;
    private final String name;
    private final String location;
    private final ApplianceType type;

    public Appliance(Long id, String name, String location, ApplianceType type) {
        this.id = id;
        this.name = requireText(name, "name");
        this.location = requireText(location, "location");
        this.type = Objects.requireNonNull(type, "type must not be null");
    }

    public static Appliance newAppliance(String name, String location, ApplianceType type) {
        return new Appliance(null, name, location, type);
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        String trimmed = value.trim();
        if (trimmed.length() > MAX_TEXT_LENGTH) {
            throw new IllegalArgumentException(
                    field + " must be at most " + MAX_TEXT_LENGTH + " characters");
        }
        return trimmed;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public ApplianceType getType() { return type; }
    public TemperatureRule rule() { return RuleFactory.forType(type); }
}