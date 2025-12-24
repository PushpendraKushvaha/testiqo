package com.testiqo.exam.engine.utils.examReuslt;

import static com.testiqo.exam.engine.utils.exam.ExamTestData.exam;
import static com.testiqo.exam.engine.utils.examResultDetails.ExamResultDetailsTestData.EXAM_QUESTION_ANSWERS_LIST;

import com.testiqo.exam.engine.entity.ExamResult;

public class ExamResultTestData {
  public static final ExamResult examResult = createExamResult();

  public static ExamResult createExamResult() {
    ExamResult result = new ExamResult();
    result.setId(1);
    result.setUid("50f66eaa-2fc7-4170-8470-feb83ddbf6b0");
    result.setCandidate("abc");
    result.setAgree(false);
    result.setExam(exam);
    result.setMarks(10.0);
    result.setEmail("abc@gmail.com");
    result.setPassed(false);
    result.setExamResultDetails(EXAM_QUESTION_ANSWERS_LIST);
    return result;
  }
}
