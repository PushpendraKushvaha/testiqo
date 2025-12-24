package com.testiqo.exam.engine.mapper;

import com.testiqo.exam.engine.dto.request.TopicRequest;
import com.testiqo.exam.engine.dto.response.TopicResponse;
import com.testiqo.exam.engine.entity.Topic;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TopicMapper {
  @Mapping(target = "domainUid", source = "topic.domain.uid")
  TopicResponse topicToResponse(Topic topic);

  List<TopicResponse> topicToResponse(List<Topic> topic);

  @Mapping(source = "domain", target = "domain")
  @Mapping(target = "uid", expression = "java(java.util.UUID.randomUUID().toString())")
  Topic requestToEntity(TopicRequest request);
}
