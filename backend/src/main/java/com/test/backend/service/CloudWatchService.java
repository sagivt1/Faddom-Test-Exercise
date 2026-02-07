package com.test.backend.service;

import com.test.backend.models.CpuRequest;
import com.test.backend.models.CpuResponse;
import com.test.backend.models.DataPoint;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClient;
import software.amazon.awssdk.services.cloudwatch.model.*;

import java.util.Comparator;

/**
 * Service for interaction with AWS CloudWatch
 * took from aws docs
 * <a href="https://docs.aws.amazon.com/code-library/latest/ug/cloudwatch_example_cloudwatch_GetMetricStatistics_section.html">...</a>
 */
@Service
public class CloudWatchService {

    private final CloudWatchClient cw;

    /**
     * Init AWS CloudWatch client.
     */
    public CloudWatchService() {
        this.cw = CloudWatchClient.builder()
                .region(Region.US_EAST_1)
                .credentialsProvider(DefaultCredentialsProvider.builder().build())
                .build();
    }

    /**
     * retrieve cpu usage data for specific ip(Ec2 instanceID).
     * @param cpuRequest object contain instanceID and list of DataPoint to populate.
     * @param instanceId aws id
     * @return data with dataPoints relevant to the instanceId
     */
    public CpuResponse getCpuData(CpuRequest cpuRequest, String instanceId) {

        // Get CPUUtilization metric from CloudWatch.
        GetMetricStatisticsRequest request = GetMetricStatisticsRequest.builder()
                .namespace("AWS/EC2")
                .metricName("CPUUtilization")
                .dimensions(Dimension.builder()
                        .name("InstanceId")
                        .value(instanceId)
                        .build())
                .startTime(cpuRequest.getStart())
                .endTime(cpuRequest.getEnd())
                .period(cpuRequest.getInterval())
                .statistics(Statistic.AVERAGE)
                .build();

        GetMetricStatisticsResponse response = cw.getMetricStatistics(request);

        // Create new cpu response object with the data from request
        CpuResponse cpuResponse = new CpuResponse();
        cpuResponse.setIp(cpuRequest.getIp());
        cpuResponse.setStart(cpuRequest.getStart());
        cpuResponse.setEnd(cpuRequest.getEnd());
        cpuResponse.setInterval(cpuRequest.getInterval());


        // Populate data object list with DataPoints
        for(Datapoint dp : response.datapoints()) {
            cpuResponse.getDataPoints().add(new DataPoint(
                    dp.timestamp(),
                    dp.average() * 100,
                    dp.unitAsString()
            ));
        }

        // Order the data because AWS CloudWatch does not guarantee order
        cpuResponse.getDataPoints().sort(Comparator.comparing(DataPoint::getTimestamp));
        return cpuResponse;
    }
}
