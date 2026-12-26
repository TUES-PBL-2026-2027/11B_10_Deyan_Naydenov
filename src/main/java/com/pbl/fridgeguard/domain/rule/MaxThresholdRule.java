package com.pbl.fridgeguard.domain.rule;

import java.math.BigDecimal;
import java.util.Objects;

public record MaxThresholdRule(BigDecimal maxCelsius) implements TemperatureRule {

    public MaxThresholdRule {
        Objects.requireNonNull(maxCelsius, "maxCelsius must not be null");
    }

    @Override
    public boolean isViolated(BigDecimal celsius) {
        return celsius.compareTo(maxCelsius) > 0;
    }
}