package com.pbl.fridgeguard.api;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.ApplianceType;

public record ApplianceResponse(long id, String name, String location, ApplianceType type) {

    static ApplianceResponse from(Appliance appliance) {
        return new ApplianceResponse(appliance.getId(), appliance.getName(),
                appliance.getLocation(), appliance.getType());
    }
}