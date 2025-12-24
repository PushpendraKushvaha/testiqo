package com.testiqo.exam.engine.utils.domain;

import static com.testiqo.exam.engine.utils.BaseResponseUtil.createBaseResponseForDelete;
import static com.testiqo.exam.engine.utils.exam.ExamTestData.examList;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.questionList;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.topicList;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.DomainRequest;
import com.testiqo.exam.engine.dto.response.DomainResponse;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;

public class DomainTestData {

  public static Domain domain = createDomain();
  public static List<Domain> domainList = createDomainList();
  public static com.testiqo.exam.engine.dto.Domain domainRequest = createDomainDto();

  public static BaseResponse createBaseResponseForSave() {
    return new BaseResponse<>(1001, "Success", createDomainResponse1());
  }

  public static DomainRequest createDomainRequest() {
    return new DomainRequest("Java");
  }

  public static BaseResponse createBaseResponseForGetAllDomain() {
    List<DomainResponse> domainResponsesList = new ArrayList<>();
    domainResponsesList.add(createDomainResponse1());
    domainResponsesList.add(createDomainResponse2());
    return new BaseResponse<>(1001, "Success", domainResponsesList);
  }

  public static BaseResponse createBaseResponseForIfDomainNotExist() {
    return new BaseResponse<>(3002, "Domain not found");
  }

  public static String saveRequestJson() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createDomainRequest());
  }

  public static String saveResponseJson() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForSave());
  }

  public static String getAllDomainResponseJson() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetAllDomain());
  }

  public static String deleteResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForDelete());
  }

  public static String domainNotExistResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForIfDomainNotExist());
  }

  public static Domain createDomain() {
    return new Domain(
        1, "Java", "13a548f9-6310-46e9-8e9a-d57302b95485", questionList, topicList, examList);
  }

  public static List<Domain> createDomainList() {
    return List.of(
        createDomain(),
        new Domain(
            2, "MySQL", "99ce95be-aeca-45a2-ac6e-30238e547199", questionList, topicList, examList));
  }

  public static Domain createDomainData() {
    final var domain = new Domain();
    domain.setName("Java");
    domain.setUid("13a548f9-6310-46e9-8e9a-d57302b95485");
    return domain;
  }

  public static com.testiqo.exam.engine.dto.Domain createDomainDto() {
    return new com.testiqo.exam.engine.dto.Domain("Java", "143b0eb2-2d5e-41a3-842f-c6381cce2790");
  }

  public static DomainResponse createDomainResponse1() {
    return new DomainResponse("java", "14ce95be-aeca-45a2-ac6e-30238e547199");
  }

  public static DomainResponse createDomainResponse2() {
    return new DomainResponse("MySQL", "99ce95be-aeca-45a2-ac6e-30238e547199");
  }
}
