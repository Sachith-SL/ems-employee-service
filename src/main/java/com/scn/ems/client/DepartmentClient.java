package com.scn.ems.client;

import com.scn.ems.dto.DepartmentDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.UUID;

@Component
public class DepartmentClient {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentClient.class);

    private final RestClient restClient;
    private final String departmentServiceUrl;

    public DepartmentClient(RestClient restClient,
            @Value("${department.service.url:http://localhost:8081}") String departmentServiceUrl) {
        this.restClient = restClient;
        this.departmentServiceUrl = departmentServiceUrl;
    }

    /**
     * Get department by id from Department Service via REST
     */
    public DepartmentDto getDepartmentById(UUID departmentId) {
        try {
            String url = departmentServiceUrl + "/department/" + departmentId;

            logger.info("Calling Department Service: {}", url);

            DepartmentDto department = restClient.get()
                    .uri(url)
                    .retrieve()
                    .body(DepartmentDto.class);

            if (department == null) {
                throw new RuntimeException("Department not found");
            }

            logger.info("Department retrieved successfully: {}", departmentId);

            return department;

        } catch (RestClientResponseException e) {
            logger.error("Failed to get department with id: {} from Department Service", departmentId, e);
            throw new RuntimeException("Department not found or Department Service is unavailable", e);
        }
    }
}
