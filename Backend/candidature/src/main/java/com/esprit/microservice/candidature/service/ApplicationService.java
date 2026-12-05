package com.esprit.microservice.candidature.service;

import com.esprit.microservice.candidature.client.CandidatClient;
import com.esprit.microservice.candidature.client.JobClient;
import com.esprit.microservice.candidature.client.dto.CandidateDto;
import com.esprit.microservice.candidature.client.dto.JobDto;
import com.esprit.microservice.candidature.dto.ApplicationRequest;
import com.esprit.microservice.candidature.dto.ApplicationResponse;
import com.esprit.microservice.candidature.dto.ApplicationUpdateRequest;
import com.esprit.microservice.candidature.entity.Application;
import com.esprit.microservice.candidature.mapper.ApplicationMapper;
import com.esprit.microservice.candidature.repository.ApplicationRepository;
import com.esprit.microservice.candidature.exception.ConflictException;
import com.esprit.microservice.candidature.exception.ResourceNotFoundException;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Candidature business logic (microservices version).
 * The candidate and the job are no longer read from the same database: they are fetched over HTTP
 * from the CANDIDAT and JOB services with OpenFeign (discovered through Eureka).
 */
@Service
@Transactional
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CandidatClient candidatClient;
    private final JobClient jobClient;

    public ApplicationService(ApplicationRepository applicationRepository,
                              CandidatClient candidatClient,
                              JobClient jobClient) {
        this.applicationRepository = applicationRepository;
        this.candidatClient = candidatClient;
        this.jobClient = jobClient;
    }

    /** Lists candidatures, optionally filtered by candidate and/or job. */
    @Transactional(readOnly = true)
    public List<ApplicationResponse> search(Long candidateId, Long jobId) {
        if (candidateId != null) {
            candidatClient.findById(candidateId); // 404 if unknown
        }
        if (jobId != null) {
            jobClient.findById(jobId); // 404 if unknown
        }
        return toResponses(applicationRepository.search(candidateId, jobId));
    }

    @Transactional(readOnly = true)
    public ApplicationResponse findById(Long id) {
        return toResponses(List.of(getApplication(id))).get(0);
    }

    /**
     * Business rules:
     * - the candidate and the job must exist (404)
     * - the job must be available (409)
     * - a candidate cannot apply twice to the same job (409)
     */
    public ApplicationResponse create(ApplicationRequest request) {
        CandidateDto candidate = candidatClient.findById(request.candidateId());
        JobDto job = jobClient.findById(request.jobId());

        if (!job.available()) {
            throw new ConflictException("Job " + job.id() + " is not available anymore");
        }
        if (applicationRepository.existsByCandidateIdAndJobId(candidate.id(), job.id())) {
            throw new ConflictException("Candidate " + candidate.id() + " already applied to job " + job.id());
        }

        Application application = new Application();
        application.setCandidateId(candidate.id());
        application.setJobId(job.id());
        application.setMotivation(request.motivation());
        application.setApplicationDate(request.applicationDate() != null ? request.applicationDate() : LocalDate.now());
        Application saved = applicationRepository.save(application);
        return ApplicationMapper.toResponse(saved, candidateSummary(candidate), jobSummary(job));
    }

    public ApplicationResponse update(Long id, ApplicationUpdateRequest request) {
        Application application = getApplication(id);
        application.setMotivation(request.motivation());
        application.setApplicationDate(request.applicationDate());
        return toResponses(List.of(application)).get(0);
    }

    public void delete(Long id) {
        applicationRepository.delete(getApplication(id));
    }

    private Application getApplication(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application", id));
    }

    // ---- enrichment with data from the other services (one call per distinct id) ----

    private List<ApplicationResponse> toResponses(List<Application> applications) {
        Map<Long, ApplicationResponse.CandidateSummary> candidates = new HashMap<>();
        Map<Long, ApplicationResponse.JobSummary> jobs = new HashMap<>();
        return applications.stream()
                .map(a -> ApplicationMapper.toResponse(a,
                        candidates.computeIfAbsent(a.getCandidateId(), this::fetchCandidate),
                        jobs.computeIfAbsent(a.getJobId(), this::fetchJob)))
                .toList();
    }

    /** If the remote service is down, the candidature is still returned, with only the id. */
    private ApplicationResponse.CandidateSummary fetchCandidate(Long id) {
        try {
            return candidateSummary(candidatClient.findById(id));
        } catch (FeignException ex) {
            return new ApplicationResponse.CandidateSummary(id, null, null, null);
        }
    }

    private ApplicationResponse.JobSummary fetchJob(Long id) {
        try {
            return jobSummary(jobClient.findById(id));
        } catch (FeignException ex) {
            return new ApplicationResponse.JobSummary(id, null, false, null);
        }
    }

    private ApplicationResponse.CandidateSummary candidateSummary(CandidateDto c) {
        return new ApplicationResponse.CandidateSummary(c.id(), c.firstname(), c.lastname(), c.email());
    }

    private ApplicationResponse.JobSummary jobSummary(JobDto j) {
        String category = j.category() != null ? j.category().name() : null;
        return new ApplicationResponse.JobSummary(j.id(), j.name(), j.available(), category);
    }
}
