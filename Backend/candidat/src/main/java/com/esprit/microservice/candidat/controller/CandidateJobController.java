package com.esprit.microservice.candidat.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esprit.microservice.candidat.client.JobClient;
import com.esprit.microservice.candidat.client.JobClient.JobDto;

@RestController
@RequestMapping("/api/candidates")
public class CandidateJobController {

    private final JobClient jobClient;

    public CandidateJobController(JobClient jobClient) {
        this.jobClient = jobClient;
    }

    @GetMapping("/jobs")
    public List<JobDto> getAllJobs() {
        return jobClient.getAllJobs();
    }

    @GetMapping("/jobs/{id}")
    public JobDto getJob(@PathVariable Long id) {
        return jobClient.getJobById(id);
    }
}
