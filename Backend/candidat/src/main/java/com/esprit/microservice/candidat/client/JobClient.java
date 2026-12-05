package com.esprit.microservice.candidat.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "job")
public interface JobClient {

    @GetMapping("/api/jobs")
    List<JobDto> getAllJobs();

    @GetMapping("/api/jobs/{id}")
    JobDto getJobById(@PathVariable("id") Long id);

    record JobDto(Long id, String name, String description, Boolean available,
                  String date, CategoryDto category) {
    }

    record CategoryDto(Long id, String name, String description) {
    }
}
