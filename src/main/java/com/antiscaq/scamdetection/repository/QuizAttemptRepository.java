package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.domain.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, String> {
}
