package com.esprit.microservice.candidature.mapper;

import com.esprit.microservice.candidature.dto.ApplicationResponse;
import com.esprit.microservice.candidature.entity.Application;

/** Converts Application entities to DTOs. The candidate and job summaries come from the other services. */
public final class ApplicationMapper {

    private ApplicationMapper() {
    }

    public static ApplicationResponse toResponse(Application application,
                                                 ApplicationResponse.CandidateSummary candidate,
                                                 ApplicationResponse.JobSummary job) {
        return new ApplicationResponse(
                application.getId(),
                application.getApplicationDate(),
                application.getMotivation(),
                candidate,
                job);
    }
}
