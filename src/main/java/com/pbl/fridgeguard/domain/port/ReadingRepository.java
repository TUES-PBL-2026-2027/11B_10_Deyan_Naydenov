package com.pbl.fridgeguard.domain.port;

import com.pbl.fridgeguard.domain.Reading;

import java.util.List;

public interface ReadingRepository {

    Reading save(Reading reading);

    // Newest first
    List<Reading> findLatestByApplianceId(long applianceId, int limit);
}