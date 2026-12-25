package com.pbl.fridgeguard.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApplianceTest {

    @Test
    void create_blankName_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> Appliance.newAppliance("   ", "Кухня", ApplianceType.FRIDGE));
    }

    @Test
    void create_nameWithSurroundingSpaces_isTrimmed() {
        Appliance appliance = Appliance.newAppliance("  Хладилник 1 ", "Кухня", ApplianceType.FRIDGE);
        assertEquals("Хладилник 1", appliance.getName());
    }

    @Test
    void create_nameLongerThan100Characters_throws() {
        String longName = "a".repeat(101);
        assertThrows(IllegalArgumentException.class,
                () -> Appliance.newAppliance(longName, "Кухня", ApplianceType.FRIDGE));
    }

    @Test
    void create_missingType_throws() {
        assertThrows(NullPointerException.class,
                () -> Appliance.newAppliance("Фризер 1", "Склад", null));
    }
}