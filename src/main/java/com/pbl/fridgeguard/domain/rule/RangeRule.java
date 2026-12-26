package com.pbl.fridgeguard.domain.rule;

import java.math.BigDecimal;
import java.util.Objects;

public record RangeRule(BigDecimal minCelsius, BigDecimal maxCelsius) implements TemperatureRule {

    public RangeRule {
        Objects.requireNonNull(minCelsius, "minCelsius must not be null");
        Objects.requireNonNull(maxCelsius, "maxCelsius must not be null");
        if (minCelsius.compareTo(maxCelsius) > 0) {
            throw new IllegalArgumentException("minCelsius must not be greater than maxCelsius");
        }
    }

    @Override
    public boolean isViolated(BigDecimal celsius) {
        return celsius.compareTo(minCelsius) < 0 || celsius.compareTo(maxCelsius) > 0;
    }
}