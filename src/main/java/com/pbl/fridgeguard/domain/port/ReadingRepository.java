package com.pbl.fridgeguard.domain.port;

import com.pbl.fridgeguard.domain.Reading;

import java.time.Instant;
import java.util.List;

public interface ReadingRepository {

    Reading save(Reading reading);

    // Newest first
    List<Reading> findLatestByApplianceId(long applianceId, int limit);
    // from inclusive, to exclusive

    List<Reading> findByApplianceIdBetween(long applianceId, Instant from, Instant to);
}