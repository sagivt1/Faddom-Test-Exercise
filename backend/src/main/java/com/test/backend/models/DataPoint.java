package com.test.backend.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

/**
 * This class represent single data point received from AWS CloudWatch
 * Java wrapper for AWS CloudWatch
 */
@Data
@AllArgsConstructor
public class DataPoint {
    private Instant timestamp;
    private Double average;
    private String unit;
}
