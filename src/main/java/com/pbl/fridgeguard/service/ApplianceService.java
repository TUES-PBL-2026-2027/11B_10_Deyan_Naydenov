package com.pbl.fridgeguard.service;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.ApplianceType;
import com.pbl.fridgeguard.domain.port.ApplianceRepository;

import java.util.List;

public class ApplianceService {

    private final ApplianceRepository appliances;

    public ApplianceService(ApplianceRepository appliances) {
        this.appliances = appliances;
    }

    public Appliance register(String name, String location, ApplianceType type) {
        Appliance appliance = Appliance.newAppliance(name, location, type);
        if (appliances.existsByName(appliance.getName())) {
            throw new DuplicateApplianceException(appliance.getName());
        }
        return appliances.save(appliance);
    }

    public Appliance getById(long id) {
        return appliances.findById(id).orElseThrow(() -> new ApplianceNotFoundException(id));
    }

    public List<Appliance> listAll() {
        return appliances.findAll();
    }
}