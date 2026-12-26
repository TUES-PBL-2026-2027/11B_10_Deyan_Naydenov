package com.pbl.fridgeguard.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class AlertTest {

    private static final Instant OPENED = Instant.parse("2026-12-27T08:00:00Z");
    private static final Instant RESOLVED = Instant.parse("2026-12-27T09:00:00Z");

    private final Alert openAlert = Alert.open(1L, 1L, OPENED).withId(1L);

    @Test
    void resolve_withAction_becomesResolved() {
        Alert resolved = openAlert.resolve("Храната е преместена, извикан е техник", RESOLVED);

        assertEquals(AlertStatus.RESOLVED, resolved.getStatus());
        assertEquals(RESOLVED, resolved.getResolvedAt());
        assertEquals("Храната е преместена, извикан е техник", resolved.getCorrectiveAction());
    }

    @Test
    void resolve_blankAction_throws() {
        assertThrows(IllegalArgumentException.class, () -> openAlert.resolve("  ", RESOLVED));
    }

    @Test
    void resolve_alreadyResolved_throws() {
        Alert resolved = openAlert.resolve("Затворена врата", RESOLVED);
        assertThrows(IllegalStateException.class, () -> resolved.resolve("Отново", RESOLVED));
    }
}