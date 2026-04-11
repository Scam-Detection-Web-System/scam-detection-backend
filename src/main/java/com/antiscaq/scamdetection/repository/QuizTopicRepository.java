package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.domain.QuizTopic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizTopicRepository extends JpaRepository<QuizTopic, String> {
    boolean existsByTopicName(String topicName);
}
