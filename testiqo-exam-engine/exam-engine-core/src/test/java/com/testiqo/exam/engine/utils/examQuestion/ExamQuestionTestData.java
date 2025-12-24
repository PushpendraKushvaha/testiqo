package com.testiqo.exam.engine.utils.examQuestion;

import static com.testiqo.exam.engine.utils.exam.ExamTestData.exam;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.createGetQuestionResponse;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.createQuestionResponse;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.question;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.questionUids;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.ExamQuestionRequest;
import com.testiqo.exam.engine.dto.response.ExamQuestionResponse;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamQuestion;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;

public class ExamQuestionTestData {
  public static final List<ExamQuestion> examQuestionList =
      createExamQuestionListData(exam, question);
  public static final ExamQuestionRequest examQuestionRequest = createExamQuestionRequest();

  public static BaseResponse createBaseResponseForSave() {
    return new BaseResponse<>(
        1001,
        "Question successfully added in exam",
        new ExamQuestionResponse(null, "6a6d6d97-4a0e-4ff8-9e86-4c4ccf353307", null));
  }

  public static BaseResponse createBaseResponseForUpdate() {
    return new BaseResponse<>(
        1001,
        "Question successfully updated in exam",
        new ExamQuestionResponse(null, "7a6d6d97-4a0e-4ff8-9e86-4c4ccf353307", null));
  }

  public static BaseResponse createBaseResponseForGetByUid() {

    List<ExamQuestionResponse> examQuestionResponseList = new ArrayList<>();
    examQuestionResponseList.add(
        new ExamQuestionResponse(
            "53553186-eb1d-4bc2-8467-b9052c77e1dd",
            "6a6d6d97-4a0e-4ff8-9e86-4c4ccf353307",
            createQuestionResponse()));
    examQuestionResponseList.add(
        new ExamQuestionResponse(
            "0f7a43ef-4ca4-4a39-a5fc-664480697b43",
            "6a6d6d97-4a0e-4ff8-9e86-4c4ccf353307",
            createQuestionResponse()));

    return new BaseResponse<>(1001, "Success", examQuestionResponseList);
  }

  public static BaseResponse createBaseResponseForGetQuestionByExamCode() {
    return new BaseResponse(1001, "Success", createGetQuestionResponse());
  }

  public static ExamQuestionRequest createExamQuestionRequest() {
    return new ExamQuestionRequest("6a6d6d97-4a0e-4ff8-9e86-4c4ccf353307", questionUids());
  }

  public static String examQuestionRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createExamQuestionRequest());
  }

  public static String saveResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForSave());
  }

  public static ExamQuestionRequest createExamQuestionUpdateRequest() {
    return new ExamQuestionRequest("6a6d6d97-4a0e-4ff8-9e86-4c4ccf353307", questionUids());
  }

  public static String examQuestionUpdateRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createExamQuestionUpdateRequest());
  }

  public static String updateResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForUpdate());
  }

  public static String getByUidResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetByUid());
  }

  public static String getQuestionByExamCodeResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetQuestionByExamCode());
  }

  public static List<ExamQuestion> createExamQuestionListData(Exam exam, Question question) {
    List<ExamQuestion> examQuestionList = new ArrayList<>();
    examQuestionList.add(
        new ExamQuestion(1, exam, question, "228f7451-2e81-42e4-9c0a-f9c3d7735dac", false));
    examQuestionList.add(
        new ExamQuestion(2, exam, question, "228f7451-2e81-42e4-9c0a-f9c3d7735dac", false));
    return examQuestionList;
  }
}
