package com.esprit.microservice.candidature.repository;

import com.esprit.microservice.candidature.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    /** Optional filters: a null parameter means "no filter". */
    @Query("""
            select a from Application a
            where (:candidateId is null or a.candidateId = :candidateId)
              and (:jobId is null or a.jobId = :jobId)
            order by a.applicationDate desc, a.id desc
            """)
    List<Application> search(@Param("candidateId") Long candidateId, @Param("jobId") Long jobId);

    boolean existsByCandidateIdAndJobId(Long candidateId, Long jobId);
}
