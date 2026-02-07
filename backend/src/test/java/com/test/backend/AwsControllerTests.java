package com.test.backend;


import com.test.backend.models.CpuRequest;
import com.test.backend.models.CpuResponse;
import com.test.backend.models.DataPoint;
import com.test.backend.service.CloudWatchService;
import com.test.backend.service.Ec2Service;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.http.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


/**
 * Unit test for AwsController
 * Use mock to test the controller
 * the services are mocked to ensure testing the controller logic
 */
@WebMvcTest(AwsController.class)
class AwsControllerTests {

    @Autowired
    private MockMvc mockMvc; // Fake browser

    @Autowired
    private ObjectMapper objectMapper; // Map Java -> Json

    @MockitoBean
    private Ec2Service ec2Service; // Fake Ec2Service

    @MockitoBean
    private CloudWatchService cloudWatchService; // Fake CloudWatchService


    /**
     * verify retrieving CPU metrics.
     * <p>
     * client send data with ip, start, end, interval.
     * ec2Service return Instance ID.
     * CloudWatchService populate DataPoint.
     * return 200 OK with populate data.
     *
     * @throws Exception
     */
    @DisplayName("Test AwsController Post/id -> ok 200 and populated DataPoint")
    @Test
    void TestGetCpuMetrics() throws Exception {

        // Create an object of CpuUsage
        CpuRequest cpuRequest = new CpuRequest();
        cpuRequest.setIp("1.1.1.1");
        cpuRequest.setStart(Instant.now());
        cpuRequest.setEnd(Instant.now().plusSeconds(3600));
        cpuRequest.setInterval(3600);

        // Mock Ec2Service return fake Instance ID
        String mockInstanceId = "Mock-Test-ID";
        // ec2 return mock instance
        when(ec2Service.findInstanceByIp(cpuRequest.getIp())).thenReturn(mockInstanceId);


        // Mock CloudWatchService
        CpuResponse cpuResponse = new CpuResponse();
        cpuResponse.setIp("1.1.1.1");
        cpuResponse.setStart(Instant.now());
        cpuResponse.setEnd(Instant.now().plusSeconds(3600));
        cpuResponse.setInterval(3600);
        cpuResponse.getDataPoints().add(
                new DataPoint(
                        Instant.now(),
                        80.0,
                        "Percent"
                )
        );

        when(cloudWatchService.getCpuData(any(CpuRequest.class),  any(String.class)))
            .thenReturn(cpuResponse);

        // Run the Test
        mockMvc.perform(post("/cpu-usage")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cpuRequest))) // Send JSON

                .andExpect(status().isOk()) // should be 200 OK
                //check CloudWatchService mock succeed
                .andExpect(jsonPath("$.dataPoints", hasSize(1)))
                .andExpect(jsonPath("$.dataPoints[0].average").value(80.0));
    }
}
