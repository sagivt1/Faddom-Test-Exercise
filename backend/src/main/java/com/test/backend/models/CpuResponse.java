package com.test.backend.models;

import lombok.Data;

import java.time.Instant;
import java.util.ArrayList;

/**
 * Represent the response of the cpu usage
 * <p>
 * server return ip, start, end, interval and list of points
 */

@Data
public class CpuResponse {

    //Ip address
    private String ip;
    // The beginning time
    private Instant start;
    // The finish time
    private Instant end;
    // The interval between sample
    private Integer interval;
    // list of points between the times
    private ArrayList<DataPoint> dataPoints;

    public CpuResponse() {
        dataPoints = new ArrayList<>();
    }

}
