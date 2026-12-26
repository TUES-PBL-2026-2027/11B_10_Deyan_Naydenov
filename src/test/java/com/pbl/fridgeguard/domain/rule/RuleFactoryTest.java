package com.pbl.fridgeguard.domain.rule;

import com.pbl.fridgeguard.domain.ApplianceType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class RuleFactoryTest {

    private final TemperatureRule fridge = RuleFactory.forType(ApplianceType.FRIDGE);
    private final TemperatureRule freezer = RuleFactory.forType(ApplianceType.FREEZER);

    private static BigDecimal c(String value) {
        return new BigDecimal(value);
    }

    @Test
    void fridge_atUpperLimit_isNotViolated() {
        assertFalse(fridge.isViolated(c("4.0")));
    }

    @Test
    void fridge_justAboveUpperLimit_isViolated() {
        assertTrue(fridge.isViolated(c("4.1")));
    }

    @Test
    void fridge_atLowerLimit_isNotViolated() {
        assertFalse(fridge.isViolated(c("0")));
    }

    @Test
    void fridge_belowZero_isViolated() {
        assertTrue(fridge.isViolated(c("-0.1")));
    }

    @Test
    void freezer_atLimit_isNotViolated() {
        assertFalse(freezer.isViolated(c("-18")));
    }

    @Test
    void freezer_justAboveLimit_isViolated() {
        assertTrue(freezer.isViolated(c("-17.9")));
    }

    @Test
    void freezer_muchColder_isNotViolated() {
        assertFalse(freezer.isViolated(c("-25")));
    }
}