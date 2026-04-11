package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.domain.QuizAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizAnswerRepository extends JpaRepository<QuizAnswer, String> {
}
