package com.testiqo.exam.engine.utils.question;

import static com.testiqo.exam.engine.utils.BaseResponseUtil.createBaseResponseForDelete;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomain;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainDto;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainResponse1;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainResponse2;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;
import static com.testiqo.exam.engine.utils.questionMcq.QuestionMcqTestData.createQuestionMcqRequest;
import static com.testiqo.exam.engine.utils.questionMcq.QuestionMcqTestData.createQuestionMcqResponse;
import static com.testiqo.exam.engine.utils.questionMcq.QuestionMcqTestData.questionMcq;
import static com.testiqo.exam.engine.utils.questionMcq.QuestionMcqTestData.questionMcqResponseList;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.createTopicDto;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.createTopicResponse1;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.createTopicResponse2;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.topic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.PageBaseResponse;
import com.testiqo.exam.engine.dto.request.QuestionFilterRequest;
import com.testiqo.exam.engine.dto.request.QuestionRequest;
import com.testiqo.exam.engine.dto.request.UpdateQuestionRequest;
import com.testiqo.exam.engine.dto.response.GetQuestionResponse;
import com.testiqo.exam.engine.dto.response.QuestionResponse;
import com.testiqo.exam.engine.dto.response.QuestionsResponse;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.entity.QuestionMcq;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.enums.ComplexityEnum;
import com.testiqo.exam.engine.enums.QuestionTypeEnum;
import com.testiqo.exam.engine.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;

public class QuestionTestData {
  public static Domain domain = createDomain();

  public static Question question = createQuestion();
  public static final Question updateQuestionRequest = createUpdateQuestionRequest();
  public static final List<Question> questionList = createQuestionsList();

  private static QuestionFilterRequest creatQuestionFilterRequest() {
    return new QuestionFilterRequest(
        "test",
        true,
        "EASY",
        "14ce95be-aeca-45a2-ac6e-30238e547177",
        "14ce95be-aeca-45a2-ac6e-30238e547199",
        1,
        1);
  }

  public static BaseResponse createBaseResponseForSave() {
    return new BaseResponse<>(1001, "Success", createQuestionResponse());
  }

  public static BaseResponse createBaseResponseForUpdate() {
    return new BaseResponse<>(
        1001,
        "Success",
        new QuestionResponse(
            "72c0a068-1c49-4db7-a825-1e22f6fc2879",
            "Java",
            QuestionTypeEnum.MCQ,
            createDomainResponse2(),
            createTopicResponse2(),
            createQuestionMcqResponse()));
  }

  public static BaseResponse createBaseResponseForGetByUid() {
    return new BaseResponse<>(1001, "Success", createQuestionResponse());
  }

  public static BaseResponse createBaseResponseForFetchAll() {
    return new BaseResponse<>(1001, "Success", createQuestionsResponse());
  }

  public static PageBaseResponse createBaseResponseForFetchByFilter() {
    return new PageBaseResponse<>(1001, "Success", 2L, 1, 0, createQuestionsResponse());
  }

  public static QuestionRequest creatQuestionRequest() {
    return new QuestionRequest(
        "Java",
        QuestionTypeEnum.MCQ,
        createDomainDto(),
        createTopicDto(),
        createQuestionMcqRequest());
  }

  private static UpdateQuestionRequest creatUpdateQuestionRequest() {
    return new UpdateQuestionRequest(
        "7753e8c5-acb2-4a6a-8640-31c326c260ea",
        "Java",
        QuestionTypeEnum.MCQ,
        createTopicDto(),
        createQuestionMcqRequest());
  }

  public static BaseResponse createBaseResponseForIfQuestionNotExist() {
    return new BaseResponse<>(2002, "Question Not Found");
  }

  public static String saveRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(creatQuestionRequest());
  }

  public static String saveResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForSave());
  }

  public static String updateRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(creatUpdateQuestionRequest());
  }

  public static String updateResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForUpdate());
  }

  public static String getByUidResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetByUid());
  }

  public static String deleteResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForDelete());
  }

  public static String fetchAllResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForFetchAll());
  }

  public static String fetchByFilterRequest() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(creatQuestionFilterRequest());
  }

  public static String fetchByFilterResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForFetchByFilter());
  }

  public static String questionNotExistResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForIfQuestionNotExist());
  }

  public static QuestionResponse createQuestionResponse() {
    return new QuestionResponse(
        "72c0a068-1c49-4db7-a825-1e22f6fc2879",
        "Java",
        QuestionTypeEnum.MCQ,
        createDomainResponse1(),
        createTopicResponse1(),
        createQuestionMcqResponse());
  }

  public static List<QuestionsResponse> createQuestionsResponse() {
    return List.of(
        new QuestionsResponse(
            "14ce95be-aeca-45a2-ac6e-30238e547199",
            "java",
            QuestionTypeEnum.MCQ,
            1,
            true,
            false,
            ComplexityEnum.EASY,
            createDomainResponse1(),
            createTopicResponse1()),
        new QuestionsResponse(
            "99ce95be-aeca-45a2-ac6e-30238e547199",
            "MySQL",
            QuestionTypeEnum.MCQ,
            1,
            true,
            false,
            ComplexityEnum.MEDIUM,
            createDomainResponse2(),
            createTopicResponse2()));
  }

  public static Question createQuestion() {
    Question question = new Question();
    question.setId(1);
    question.setUid("828dc55b-0089-4213-91e8-0406a00a53c3");
    question.setQuestion("Java");
    question.setType(QuestionTypeEnum.MCQ);
    question.setMarks(1);
    question.setDomain(domain);
    question.setTopic(topic);
    question.setTheoretical(true);
    question.setQuestionMcq(questionMcq);
    return question;
  }

  public static Question createUpdateQuestionRequest() {
    Question updateQuestionRequest = new Question();
    updateQuestionRequest.setUid("828dc55b-0089-4213-91e8-0406a00a53c3");
    updateQuestionRequest.setQuestion("Java");
    updateQuestionRequest.setType(QuestionTypeEnum.MCQ);
    updateQuestionRequest.setTopic(topic);
    updateQuestionRequest.setQuestionMcq(questionMcq);
    return updateQuestionRequest;
  }

  public static Question createQuestion(Domain domain, Topic topic, List<QuestionMcq> questionMcq) {
    Question question = new Question();
    question.setUid("828dc55b-0089-4213-91e8-0406a00a53c3");
    question.setQuestion("Java");
    question.setType(QuestionTypeEnum.MCQ);
    question.setMarks(1);
    question.setDomain(domain);
    question.setTopic(topic);
    question.setTheoretical(false);
    question.setArchive(false);
    question.setDeleted(false);
    question.setComplexity(ComplexityEnum.EASY);
    question.setQuestionMcq(questionMcq);
    return question;
  }

  public static Question createSecondQuestion(
      Domain domain, Topic topic, List<QuestionMcq> questionMcq) {
    Question secondQuestion = new Question();
    secondQuestion.setUid("828dc55b-0089-4213-91e8-0406a00a53c3");
    secondQuestion.setQuestion("Java");
    secondQuestion.setType(QuestionTypeEnum.MCQ);
    secondQuestion.setMarks(13);
    secondQuestion.setDomain(domain);
    secondQuestion.setTopic(topic);
    secondQuestion.setTheoretical(false);
    secondQuestion.setArchive(false);
    secondQuestion.setDeleted(false);
    secondQuestion.setComplexity(ComplexityEnum.EASY);
    secondQuestion.setQuestionMcq(questionMcq);
    return secondQuestion;
  }

  public static List<Question> createQuestionsList() {
    List<Question> questions = new ArrayList<>();
    questions.add(createQuestion(domain, topic, questionMcq));
    questions.add(createSecondQuestion(domain, topic, questionMcq));
    return questions;
  }

  public static List<String> questionUids() {
    return List.of("c7fe56fe-3349-4557-bae5-b1765807a150", "d8fe56fe-3349-4557-bae5-b1765807a150");
  }

  public static GetQuestionResponse createGetQuestionResponse() {
    return new GetQuestionResponse(
        "TQJANZW23072811",
        "a3b6f713-f3e5-4bfb-b087-bf3cf3424b3a",
        "is that Polymorphism ?",
        QuestionTypeEnum.MCQ,
        1,
        questionMcqResponseList());
  }
}
