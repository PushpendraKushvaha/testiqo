package com.testiqo.exam.engine.handler;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.TopicRequest;
import com.testiqo.exam.engine.dto.response.TopicResponse;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.mapper.TopicMapper;
import com.testiqo.exam.engine.service.TopicService;
import com.testiqo.exam.engine.utils.Constant;
import java.util.List;
import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

@Service
public class TopicHandler {

  private final TopicService topicService;

  private final TopicMapper topicMapper;

  private final MessageSource messageSource;

  TopicHandler(
      final TopicService topicService,
      final TopicMapper topicMapper,
      final MessageSource messageSource) {
    this.topicService = topicService;
    this.topicMapper = topicMapper;
    this.messageSource = messageSource;
  }

  public BaseResponse<TopicResponse> save(TopicRequest request) {
    Topic topic = topicMapper.requestToEntity(request);
    topicService.save(topic);
    TopicResponse topicResponse = topicMapper.topicToResponse(topic);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.saved.response",
            new String[] {Constant.TOPIC, request.name()},
            Locale.getDefault()),
        topicResponse);
  }

  public BaseResponse<List<TopicResponse>> getByDomainUid(String domainUid) {
    List<Topic> topicList = topicService.getByDomainUid(domainUid);
    if (!topicList.isEmpty()) {
      List<TopicResponse> topicResponse = topicMapper.topicToResponse(topicList);
      return new BaseResponse<>(
          ResultCode.SUCCESS.getValue(),
          messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
          topicResponse);
    }
    return new BaseResponse<>(
        ResultCode.TOPIC_NOT_FOUND.getValue(),
        messageSource.getMessage(
            "api.no.data.found.for.uid",
            new String[] {Constant.TOPIC, domainUid},
            Locale.getDefault()),
        null);
  }

  public BaseResponse<List<TopicResponse>> getAll() {
    List<Topic> topicList = topicService.getAll();
    if (!topicList.isEmpty()) {
      List<TopicResponse> topicResponse = topicMapper.topicToResponse(topicList);
      return new BaseResponse<>(
          ResultCode.SUCCESS.getValue(),
          messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
          topicResponse);
    }
    return new BaseResponse<>(
        ResultCode.TOPIC_NOT_FOUND.getValue(),
        messageSource.getMessage(
            "api.no.data.found", new String[] {Constant.TOPIC}, Locale.getDefault()),
        null);
  }

  public BaseResponse<Void> delete(String uid) {
    topicService.delete(uid);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.deleted.response",
            new String[] {Constant.TOPIC},
            Locale.getDefault()));
  }
}
