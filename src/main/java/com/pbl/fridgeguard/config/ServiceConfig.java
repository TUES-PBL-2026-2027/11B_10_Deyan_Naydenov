package com.pbl.fridgeguard.config;

import com.pbl.fridgeguard.domain.port.AlertListener;
import com.pbl.fridgeguard.domain.port.AlertRepository;
import com.pbl.fridgeguard.domain.port.ApplianceRepository;
import com.pbl.fridgeguard.domain.port.ReadingRepository;
import com.pbl.fridgeguard.infrastructure.notify.ConsoleAlertListener;
import com.pbl.fridgeguard.infrastructure.persistence.jpa.*;
import com.pbl.fridgeguard.service.AlertService;
import com.pbl.fridgeguard.service.ApplianceService;
import com.pbl.fridgeguard.service.ReadingService;
import com.pbl.fridgeguard.service.alert.AlertPublisher;
import com.pbl.fridgeguard.service.report.ReportService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;
import java.util.List;

@Configuration
public class ServiceConfig {

    private static final ZoneId BUSINESS_ZONE = ZoneId.of("Europe/Sofia");

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }

    @Bean
    ApplianceRepository applianceRepository(SpringDataApplianceRepository jpa) {
        return new JpaApplianceRepository(jpa);
    }

    @Bean
    ReadingRepository readingRepository(SpringDataReadingRepository jpa) {
        return new JpaReadingRepository(jpa);
    }

    @Bean
    AlertRepository alertRepository(SpringDataAlertRepository jpa) {
        return new JpaAlertRepository(jpa);
    }

    @Bean
    AlertListener consoleAlertListener() {
        return new ConsoleAlertListener();
    }

    @Bean
    AlertPublisher alertPublisher(List<AlertListener> listeners) {
        return new AlertPublisher(listeners);
    }

    @Bean
    ApplianceService applianceService(ApplianceRepository appliances) {
        return new ApplianceService(appliances);
    }

    @Bean
    AlertService alertService(ReadingRepository readings, AlertRepository alerts,
                              AlertPublisher publisher, Clock clock) {
        return new AlertService(readings, alerts, publisher, clock);
    }

    @Bean
    ReadingService readingService(ApplianceRepository appliances, ReadingRepository readings,
                                  AlertService alertService, Clock clock) {
        return new ReadingService(appliances, readings, alertService, clock);
    }

    @Bean
    ReportService reportService(ApplianceRepository appliances, ReadingRepository readings,
                                AlertRepository alerts) {
        return new ReportService(appliances, readings, alerts, BUSINESS_ZONE);
    }
}