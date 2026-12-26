package com.pbl.fridgeguard.service;

import com.pbl.fridgeguard.domain.Appliance;
import com.pbl.fridgeguard.domain.ApplianceType;
import com.pbl.fridgeguard.infrastructure.persistence.InMemoryApplianceRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApplianceServiceTest {

    private final ApplianceService service = new ApplianceService(new InMemoryApplianceRepository());

    @Test
    void register_newAppliance_getsId() {
        Appliance appliance = service.register("Хладилник 1", "Кухня", ApplianceType.FRIDGE);
        assertNotNull(appliance.getId());
    }

    @Test
    void register_duplicateName_throws() {
        service.register("Хладилник 1", "Кухня", ApplianceType.FRIDGE);
        assertThrows(DuplicateApplianceException.class,
                () -> service.register("Хладилник 1", "Бар", ApplianceType.FRIDGE));
    }

    @Test
    void getById_unknownId_throws() {
        assertThrows(ApplianceNotFoundException.class, () -> service.getById(99));
    }

    @Test
    void listAll_afterTwoRegistrations_returnsBoth() {
        service.register("Хладилник 1", "Кухня", ApplianceType.FRIDGE);
        service.register("Фризер 1", "Склад", ApplianceType.FREEZER);
        assertEquals(2, service.listAll().size());
    }
}