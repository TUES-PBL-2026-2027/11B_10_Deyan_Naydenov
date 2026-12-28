package com.pbl.fridgeguard.api;

import com.pbl.fridgeguard.domain.ApplianceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateApplianceRequest(@NotBlank String name, @NotBlank String location,
                                     @NotNull ApplianceType type) {
}