package com.testiqo.exam.engine.service;

import com.testiqo.exam.engine.dto.request.ExamQuestionRequest;
import com.testiqo.exam.engine.dto.response.GetQuestionResponse;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamQuestion;
import java.util.List;

public interface ExamQuestionService {
  void save(ExamQuestionRequest examUid);

  void update(ExamQuestionRequest request);

  List<ExamQuestion> findAllQuestionsByExam(Exam exam);

  GetQuestionResponse getQuestionByExamCode(String examUid, String examResultUid);

  List<ExamQuestion> getAllQuestionByExamUid(String examUid);
}
