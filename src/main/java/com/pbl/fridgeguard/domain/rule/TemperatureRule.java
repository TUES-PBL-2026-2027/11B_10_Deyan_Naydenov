package com.pbl.fridgeguard.domain.rule;

import java.math.BigDecimal;

public interface TemperatureRule {

    boolean isViolated(BigDecimal celsius);
}