package com.esprit.microservice.candidature.client;

import com.esprit.microservice.candidature.client.dto.JobDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client to the JOB microservice.
 * To call it directly without Eureka, set clients.job.url=http://localhost:8082
 */
@FeignClient(name = "job", url = "${clients.job.url:}")
public interface JobClient {

    @GetMapping("/api/jobs/{id}")
    JobDto findById(@PathVariable("id") Long id);
}
