package com.pbl.fridgeguard.api;

import com.pbl.fridgeguard.domain.ReadingSource;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;

public record RecordReadingRequest(@NotNull BigDecimal celsius, @NotNull Instant takenAt,
                                   @NotNull ReadingSource source) {
}