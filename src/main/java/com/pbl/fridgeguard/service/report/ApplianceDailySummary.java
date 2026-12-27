package com.pbl.fridgeguard.service.report;

import java.math.BigDecimal;

public record ApplianceDailySummary(long applianceId, String applianceName,
                                    BigDecimal minCelsius, BigDecimal maxCelsius, BigDecimal avgCelsius,
                                    int readingCount, long alertCount, boolean missingData) {

    public static ApplianceDailySummary missingData(long applianceId, String applianceName, long alertCount) {
        return new ApplianceDailySummary(applianceId, applianceName, null, null, null, 0, alertCount, true);
    }
}