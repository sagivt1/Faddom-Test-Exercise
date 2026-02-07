package com.test.backend.models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CpuUsageTests {

    @DisplayName("Test for valid time of start and end")
    @Test
    void testIsValidTimeRange() {

        CpuRequest cpuUsage = new CpuRequest();

        cpuUsage.setStart(Instant.parse("2026-01-01T10:00:00Z"));
        cpuUsage.setEnd(Instant.parse("2026-01-02T10:00:00Z"));

        assertTrue(cpuUsage.isValidTimeRange(), "Ending time must be after starting time");

    }

    @DisplayName("Test for Invalid time of start and end")
    @Test
    void testIsInValidTimeRange() {
        CpuRequest cpuUsage = new CpuRequest();

        cpuUsage.setStart(Instant.parse("2026-01-02T10:00:00Z"));
        cpuUsage.setEnd(Instant.parse("2026-01-01T10:00:00Z"));

        assertFalse(cpuUsage.isValidTimeRange(), "Ending time must be after starting time");
    }

}
