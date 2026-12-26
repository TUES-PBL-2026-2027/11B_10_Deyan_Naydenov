package com.pbl.fridgeguard.domain.rule;

import com.pbl.fridgeguard.domain.ApplianceType;

import java.math.BigDecimal;

public final class RuleFactory {

    static final BigDecimal FRIDGE_MIN_C = new BigDecimal("0");
    static final BigDecimal FRIDGE_MAX_C = new BigDecimal("4");
    static final BigDecimal FREEZER_MAX_C = new BigDecimal("-18");

    private RuleFactory() {
    }

    // The only place that knows which rule belongs to which type.
    // A new ApplianceType without a case here will not compile.
    public static TemperatureRule forType(ApplianceType type) {
        return switch (type) {
            case FRIDGE -> new RangeRule(FRIDGE_MIN_C, FRIDGE_MAX_C);
            case FREEZER -> new MaxThresholdRule(FREEZER_MAX_C);
        };
    }
}