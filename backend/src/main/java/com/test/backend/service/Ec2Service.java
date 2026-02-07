package com.test.backend.service;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ec2.Ec2Client;
import software.amazon.awssdk.services.ec2.model.*;
import software.amazon.awssdk.services.ec2.model.Filter;
import software.amazon.awssdk.services.ec2.model.DescribeInstancesResponse;
import software.amazon.awssdk.services.ec2.model.DescribeInstancesRequest;

import java.util.NoSuchElementException;

/**
 * Service for interaction with AWS Ec2 to return instanceId for any input ip.
 * <p>
 * This Service requires AWS credentials to be set.
 * mostly from aws docs:
 * <a href="https://docs.aws.amazon.com/code-library/latest/ug/ec2_example_ec2_DescribeInstances_section.html">...</a>
 * <a href="https://docs.aws.amazon.com/AWSEC2/latest/APIReference/API_DescribeInstances.html">...</a>
 */
//todo: add this to readMe aws ec2 describe-instances --filters "Name=private-ip-address,Values=172.31.88.161" for hardcode

@Service
public class Ec2Service {
    final Ec2Client ec2;

    /**
     * AWS Init Ec2 client.
     */
    public Ec2Service() {
       ec2 = Ec2Client.builder()
               .region(Region.US_EAST_1)
               .credentialsProvider(DefaultCredentialsProvider.builder().build())
               .build();
    }

    /**
     * Locate Ec2 instanceId based on the received ip address.
     *
     * @param ip IP Address.
     * @return unique AWS instanceId from Ec2.
     * @exception NoSuchElementException if not instanceID found.
     * @exception IllegalStateException if there is connection or credential error.
     */
    public String findInstanceByIp(String ip) {
        try {
            // Filter by ip address
            DescribeInstancesRequest request = DescribeInstancesRequest.builder()
                    .filters(Filter.builder().name("private-ip-address").
                            values(ip).
                            build()).build();

            DescribeInstancesResponse response = ec2.describeInstances(request);

            // From reservations get the first instance data
            for(Reservation reservation : response.reservations()) {
                for(Instance instance : reservation.instances()) {
                    return instance.instanceId();
                }
            }

            throw new NoSuchElementException("No Instance found with ip: " + ip);
        } catch (Ec2Exception e) {
            throw new IllegalStateException("Aws Error: " + e.getMessage());
        }
    }
}
