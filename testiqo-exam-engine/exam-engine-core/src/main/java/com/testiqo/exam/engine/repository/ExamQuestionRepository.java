package com.testiqo.exam.engine.repository;

import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamQuestion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamQuestionRepository extends JpaRepository<ExamQuestion, Integer> {

  List<ExamQuestion> findAllQuestionsByExam(Exam exam);

  @Query("select eq from ExamQuestion eq where eq.exam.examCode = :examCode")
  List<ExamQuestion> findByExamCode(@Param("examCode") String examCode);

  void deleteByExam(Exam exam);
}
