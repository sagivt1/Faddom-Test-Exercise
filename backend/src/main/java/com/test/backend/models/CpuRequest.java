package com.test.backend.models;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

/**
 * Represent the request for Cpu usage data
 * <p>
 * client provide ip, start, end, interval
 */
@Data
public class CpuRequest
{
    //Ip address for the Ec2 instance
    @NotBlank(message = "IP address is requeue")
    private String ip;

    // The beginning time
    @NotNull(message = "Start time is required")
    private Instant start;

    // The finish time
    @NotNull(message = "End time is required")
    private Instant end;

    // The interval between sample
    @NotNull(message = "Interval time is required")
    @Min(value = 1, message = "Interval must be at least 1")
    private Integer interval;

    // Validation logic to ensure that end come after start
    @AssertTrue(message = "Ending time must be after starting time")
    public boolean isValidTimeRange() {
        return end.isAfter(start);
    }
}
