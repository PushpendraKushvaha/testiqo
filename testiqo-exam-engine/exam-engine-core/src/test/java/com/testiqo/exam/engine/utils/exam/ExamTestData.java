package com.testiqo.exam.engine.utils.exam;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainData;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainDto;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainResponse1;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.PageBaseResponse;
import com.testiqo.exam.engine.dto.request.ExamFilterRequest;
import com.testiqo.exam.engine.dto.request.ExamRequest;
import com.testiqo.exam.engine.dto.request.UpdateExamRequest;
import com.testiqo.exam.engine.dto.response.ExamResponse;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;

public class ExamTestData {

  public static final Exam exam = createExamData(createDomainData());
  public static final List<Exam> examList = createExamList();

  public static BaseResponse createBaseResponseForSave() {
    return new BaseResponse<>(1001, "Exam : Java is saved successfully", examResponse());
  }

  public static BaseResponse createBaseResponseForUpdate() {
    return new BaseResponse<>(1001, "Exam : Java is updated successfully", examResponse());
  }

  public static BaseResponse createBaseResponseForDelete() {
    return new BaseResponse<>(1001, "Exam is deleted successfully");
  }

  public static BaseResponse createBaseResponseForGetByUid() {
    return new BaseResponse<>(1001, "Success", examResponse());
  }

  public static PageBaseResponse createBaseResponseForGetByFilter() {
    List<ExamResponse> examResponseList = new ArrayList<>();
    examResponseList.add(examResponse());
    return new PageBaseResponse(1001, "Success", 1L, 1, 0, examResponseList);
  }

  public static ExamRequest createSaveRequest() {
    return new ExamRequest("Java", "Java 21", 60, createDomainDto(), 50, 23.0, false, 0.0);
  }

  public static UpdateExamRequest createUpdateRequest() {
    return new UpdateExamRequest(
        "b517c958-1af4-4373-b723-c5ed81235a71", "Java", "MCQ", 60, 50, 23.0, false, 0.0);
  }

  public static ExamFilterRequest createExamFilterRequest() {
    return new ExamFilterRequest(false, "What", "09f2f437-5351-44af-b09a-eb5ca21f58eb", 0, 1);
  }

  public static String saveRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createSaveRequest());
  }

  public static String saveResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForSave());
  }

  public static String updateRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createUpdateRequest());
  }

  public static String updateResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForUpdate());
  }

  public static String deleteResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForDelete());
  }

  public static String getByUidResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetByUid());
  }

  public static String getByFilterRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createExamFilterRequest());
  }

  public static String getByFilterResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetByFilter());
  }

  public static ExamResponse examResponse() {
    return new ExamResponse(
        "b517c958-1af4-4373-b723-c5ed81235a71",
        "Java",
        "MCQ",
        60,
        50,
        23.0,
        "TQJAYJO23053112",
        createDomainResponse1(),
        false,
        0.0);
  }

  public static List<Exam> createExamList() {
    return List.of(
        new Exam(
            null,
            "MySQL",
            "13a548f9-6310-46e9-8e9a-d57302b95485",
            "MCQ",
            60,
            50,
            40d,
            "EXAM123",
            domain,
            false,
            false,
            false,
            0.0),
        new Exam(
            null,
            "JAVA",
            "12a548f9-6310-46e9-8e9a-d57302b95485",
            "MCQ",
            60,
            50,
            40d,
            "EXAM1234",
            domain,
            false,
            false,
            false,
            0.0),
        new Exam(
            null,
            "MySQL",
            "14a548f9-6310-46e9-8e9a-d57302b95485",
            "MCQ",
            60,
            50,
            40d,
            "EXAM1235",
            domain,
            false,
            false,
            false,
            0.0));
  }

  public static Exam createExamData(Domain domain) {
    Exam exam = new Exam();
    exam.setUid("13a548f9-6310-46e9-8e9a-d57302b95485");
    exam.setName("MySQL");
    exam.setDescription("MCQ");
    exam.setDuration(60);
    exam.setTotalMarks(50);
    exam.setPassMarks(40d);
    exam.setExamCode("EXAM123");
    exam.setDomain(domain);
    exam.setArchive(false);
    exam.setDeleted(false);
    return exam;
  }
}
