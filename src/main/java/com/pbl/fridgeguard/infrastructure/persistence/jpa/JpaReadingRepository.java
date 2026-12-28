package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import com.pbl.fridgeguard.domain.Reading;
import com.pbl.fridgeguard.domain.port.ReadingRepository;
import org.springframework.data.domain.Limit;

import java.time.Instant;
import java.util.List;

public class JpaReadingRepository implements ReadingRepository {

    private final SpringDataReadingRepository jpa;

    public JpaReadingRepository(SpringDataReadingRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Reading save(Reading reading) {
        return jpa.save(ReadingEntity.fromDomain(reading)).toDomain();
    }

    @Override
    public List<Reading> findLatestByApplianceId(long applianceId, int limit) {
        return jpa.findByApplianceIdOrderByTakenAtDesc(applianceId, Limit.of(limit))
                .stream().map(ReadingEntity::toDomain).toList();
    }

    @Override
    public List<Reading> findByApplianceIdBetween(long applianceId, Instant from, Instant to) {
        return jpa.findByApplianceIdAndTakenAtGreaterThanEqualAndTakenAtLessThan(applianceId, from, to)
                .stream().map(ReadingEntity::toDomain).toList();
    }
}