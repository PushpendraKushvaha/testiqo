package com.testiqo.exam.engine.repository;

import com.testiqo.exam.engine.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamRepository
    extends JpaRepository<Exam, Integer>, JpaSpecificationExecutor<Exam> {
  Exam findByUid(String uid);

  Exam findByExamCode(String examCode);
}
