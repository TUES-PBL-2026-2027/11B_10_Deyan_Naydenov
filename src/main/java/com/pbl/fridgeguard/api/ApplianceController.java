package com.pbl.fridgeguard.api;

import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.service.ApplianceService;
import com.pbl.fridgeguard.service.ReadingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appliances")
public class ApplianceController {

    private final ApplianceService applianceService;
    private final ReadingService readingService;

    public ApplianceController(ApplianceService applianceService, ReadingService readingService) {
        this.applianceService = applianceService;
        this.readingService = readingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApplianceResponse register(@Valid @RequestBody CreateApplianceRequest request) {
        return ApplianceResponse.from(
                applianceService.register(request.name(), request.location(), request.type()));
    }

    @GetMapping
    public List<ApplianceResponse> list() {
        return applianceService.listAll().stream().map(ApplianceResponse::from).toList();
    }

    @PostMapping("/{applianceId}/readings")
    @ResponseStatus(HttpStatus.CREATED)
    public Reading recordReading(@PathVariable long applianceId,
                                 @Valid @RequestBody RecordReadingRequest request) {
        return readingService.record(applianceId, request.celsius(), request.takenAt(), request.source());
    }
}