package com.test.backend;

import com.test.backend.models.CpuRequest;


import com.test.backend.models.CpuResponse;
import com.test.backend.service.CloudWatchService;
import com.test.backend.service.Ec2Service;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Random;

import com.test.backend.models.DataPoint;

/**
 * Rest controller to retrieve AWS metrics
 * <p>
 * Receives request with ip address.
 * Get instanceId from the ip
 * return CPU metrics
 */
@RestController
public class AwsController {

    private final Ec2Service ec2Service;
    private final CloudWatchService cloudWatchService;

    public AwsController(Ec2Service ec2Service, CloudWatchService cloudWatchService) {
        this.ec2Service = ec2Service;
        this.cloudWatchService = cloudWatchService;
    }

    /**
     * Retrieve CPU usage data for instanceId from AWS CloudWatch by its ip.
     *
     * @param request contains ip, start, end , intervals.
     * @return Data with populated list of DataPoint.
     */
    @PostMapping("/cpu-usage")
    public ResponseEntity<CpuResponse> getCpuMetrics(@RequestBody @Valid CpuRequest request) {

        // Ip -> instanceID
        String instanceId = ec2Service.findInstanceByIp(request.getIp());
        // Get Cpu Metric
        CpuResponse cpuResponse = cloudWatchService.getCpuData(request, instanceId);

        return ResponseEntity.ok(cpuResponse);
    }

    // just for manual testing
    @PostMapping("/cpu-usage-demo")
    public ResponseEntity<CpuResponse> test(@RequestBody  @Valid CpuRequest cpuRequest) {

        System.out.println(cpuRequest);
        System.out.println("Backend received " + cpuRequest.getIp());

        CpuResponse cpuResponse = new CpuResponse();
        cpuResponse.setIp(cpuRequest.getIp());
        cpuResponse.setStart(cpuRequest.getStart());
        cpuResponse.setEnd(cpuRequest.getEnd());
        cpuResponse.setInterval(cpuRequest.getInterval());

        // 2. Generate Mock Data Points
        // We look at the 'start' time requested and generate 10 points from there
        for (int i = 0; i < 10; i++) {
            // Add to the list inside your object
            cpuResponse.getDataPoints().add(new DataPoint(Instant.now().plusSeconds(i * 100), 80.0 + new Random().nextDouble(0.11) + -0.11, "Percent"));
        }
        return ResponseEntity.ok(cpuResponse);
    }

    /**
     * Exception handler for AwsController
     * @param e Exception during request process.
     * @return 400 response with error message
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handelInvalidInput(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

}
