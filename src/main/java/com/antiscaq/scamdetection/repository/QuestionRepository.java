package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.domain.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, String> {
    @Query("SELECT q FROM Question q WHERE q.quizTopic.topicId = :topicId")
    List<Question> findByTopicId(String topicId);

    boolean existsByContent(String content);
}
