package com.testiqo.exam.engine.utils.topic;

import static com.testiqo.exam.engine.utils.BaseResponseUtil.createBaseResponseForDelete;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domainRequest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.TopicRequest;
import com.testiqo.exam.engine.dto.response.TopicResponse;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;

public class TopicTestData {
  public static Topic topic = createTopic(domain);
  public static List<Topic> topicList = createTopicList();
  public static List<TopicResponse> topicResponseList = createTopicResponseList();

  public static TopicRequest createTopicRequest() {
    return new TopicRequest(domainRequest, "AOP");
  }

  public static BaseResponse createBaseResponseForSave() {
    return new BaseResponse<>(1001, "Success", createTopicResponse1());
  }

  public static BaseResponse createBaseResponseForGetByDomainUid() {
    return new BaseResponse<>(1001, "Success", topicResponseList);
  }

  public static BaseResponse createBaseResponseForGetAll() {
    return new BaseResponse<>(1001, "Success", topicResponseList);
  }

  public static BaseResponse createBaseResponseForIfTopicNotExist() {
    return new BaseResponse<>(4002, "Topic not found");
  }

  public static String saveRequestJson() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createTopicRequest());
  }

  public static String saveResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForSave());
  }

  public static String getByDomainUidResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetByDomainUid());
  }

  public static String getAllResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForGetAll());
  }

  public static String deleteResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForDelete());
  }

  public static String ifTopicNotExistResponse() throws JsonProcessingException {
    return JsonUtil.convertObjectToFormattedJson(createBaseResponseForIfTopicNotExist());
  }

  public static Topic createTopic(com.testiqo.exam.engine.entity.Domain domain) {
    Topic topic = new Topic();
    topic.setName("Java");
    topic.setUid("35f66eaa-2fc7-4170-8470-feb83ddbf6b0");
    topic.setDomain(domain);
    return topic;
  }

  public static List<Topic> createTopicList() {
    List<Topic> topics = new ArrayList<>();
    topics.add(createTopic(domain));
    topics.add(getSecondTopic());
    return topics;
  }

  public static Topic getSecondTopic() {
    Topic topic2 = new Topic();
    topic2.setUid("55f66eaa-2fc7-4170-8470-feb83ddbf6b0");
    topic2.setName("MySQL");
    topic2.setDomain(domain);
    return topic2;
  }

  public static com.testiqo.exam.engine.dto.Topic createTopicDto() {
    return new com.testiqo.exam.engine.dto.Topic("OOPs", "6894c5d5-9c32-45eb-9664-d4bd7f085fa7");
  }

  public static TopicResponse createTopicResponse1() {
    return new TopicResponse(
        "14ce95be-aeca-45a2-ac6e-30238e547199", "6894c5d5-9c32-45eb-9664-d4bd7f085fa7", "OOPS");
  }

  public static TopicResponse createTopicResponse2() {
    return new TopicResponse(
        "55f66eaa-aeca-45a2-ac6e-30238e547199", "6894c5d5-9c32-45eb-9664-d4bd7f085fa7", "MySQL");
  }

  public static List<TopicResponse> createTopicResponseList() {
    return List.of(createTopicResponse1(), createTopicResponse2());
  }
}
