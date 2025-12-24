package com.testiqo.exam.engine.repository;

import com.testiqo.exam.engine.entity.ExamResultQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamResultQuestionRepository
        extends JpaRepository<ExamResultQuestion, Integer>, JpaSpecificationExecutor<ExamResultQuestion> {
    ExamResultQuestion findById(String uid);
}
