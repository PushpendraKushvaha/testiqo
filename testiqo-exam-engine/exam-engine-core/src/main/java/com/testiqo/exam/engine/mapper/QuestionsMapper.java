package com.testiqo.exam.engine.mapper;

import com.testiqo.exam.engine.dto.request.QuestionRequest;
import com.testiqo.exam.engine.dto.request.UpdateQuestionRequest;
import com.testiqo.exam.engine.dto.response.QuestionResponse;
import com.testiqo.exam.engine.dto.response.QuestionsResponse;
import com.testiqo.exam.engine.dto.response.TopicWiseQuestionSummary;
import com.testiqo.exam.engine.dto.response.ViewExamResponse;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.projection.DomainTopicWiseQuestionSummary;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface QuestionsMapper {

  List<QuestionsResponse> toModel(List<Question> questions);

  @Mapping(target = "uid", expression = "java(java.util.UUID.randomUUID().toString())")
  @Mapping(target = "createdDate", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(
      target = "complexity",
      expression = "java(com.testiqo.exam.engine.enums.ComplexityEnum.EASY)")
  Question requestToEntity(QuestionRequest questionRequest);

  QuestionResponse entityToResponse(Question question);

  @Mapping(target = "updatedDate", expression = "java(java.time.LocalDateTime.now())")
  @Mapping(
      target = "complexity",
      expression = "java(com.testiqo.exam.engine.enums.ComplexityEnum.EASY)")
  Question responseToEntity(UpdateQuestionRequest request);

  @Mapping(target = "question", source = "questionList")
  @Mapping(target = "examUid", source = "exam.uid")
  ViewExamResponse toResponse(Exam exam, List<Question> questionList);

  List<QuestionResponse> toResponse(List<Question> questionList);

  List<TopicWiseQuestionSummary> toTopicWiseQuestionSummary(
      List<DomainTopicWiseQuestionSummary> request);
}
