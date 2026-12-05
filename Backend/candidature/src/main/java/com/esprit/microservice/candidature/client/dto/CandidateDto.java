package com.esprit.microservice.candidature.client.dto;

/** Part of the candidate returned by the CANDIDAT service (unknown JSON fields are ignored). */
public record CandidateDto(Long id, String firstname, String lastname, String email) {
}
