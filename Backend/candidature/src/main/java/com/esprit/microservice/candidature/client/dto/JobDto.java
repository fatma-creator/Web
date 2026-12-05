package com.esprit.microservice.candidature.client.dto;

/** Part of the job returned by the JOB service (unknown JSON fields are ignored). */
public record JobDto(Long id, String name, boolean available, CategoryDto category) {

    public record CategoryDto(Long id, String name) {
    }
}
