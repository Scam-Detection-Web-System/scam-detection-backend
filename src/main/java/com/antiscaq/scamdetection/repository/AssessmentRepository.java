package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.domain.Assessment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AssessmentRepository extends JpaRepository<Assessment, String> {
    boolean existsByPhoneNumber(String phoneNumber);
    Optional<Assessment> findByPhoneNumber(String phoneNumber);

    @Query("SELECT a FROM Assessment a")
    Page<Assessment> getAllAssessments(Pageable pageable);

    long count();
}
