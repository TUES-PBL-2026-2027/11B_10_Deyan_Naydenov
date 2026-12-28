package com.pbl.fridgeguard.infrastructure.persistence.jpa;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface SpringDataReadingRepository extends JpaRepository<ReadingEntity, Long> {

    List<ReadingEntity> findByApplianceIdOrderByTakenAtDesc(long applianceId, Limit limit);

    List<ReadingEntity> findByApplianceIdAndTakenAtGreaterThanEqualAndTakenAtLessThan(
            long applianceId, Instant from, Instant to);
}