package com.esprit.microservice.candidature.client;

import com.esprit.microservice.candidature.client.dto.CandidateDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client to the CANDIDAT microservice.
 * By default the service is found through Eureka (name = "candidat").
 * To call it directly without Eureka, set clients.candidat.url=http://localhost:8081
 */
@FeignClient(name = "candidat", url = "${clients.candidat.url:}")
public interface CandidatClient {

    @GetMapping("/api/candidates/{id}")
    CandidateDto findById(@PathVariable("id") Long id);
}
