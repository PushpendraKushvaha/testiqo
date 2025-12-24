package com.testiqo.exam.engine.mapper;

import com.testiqo.exam.engine.dto.request.ExamQuestionRequest;
import com.testiqo.exam.engine.dto.response.ExamQuestionResponse;
import com.testiqo.exam.engine.dto.response.GetQuestionResponse;
import com.testiqo.exam.engine.entity.ExamQuestion;
import com.testiqo.exam.engine.entity.Question;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamQuestionMapper {

  @Mapping(target = "examUid", source = "examQuestion.exam.uid")
  ExamQuestionResponse examQuestionToResponse(ExamQuestion examQuestion);

  List<ExamQuestionResponse> examQuestionToResponse(List<ExamQuestion> examQuestionList);

  @Mapping(target = "uid", expression = "java(java.util.UUID.randomUUID().toString())")
  @Mapping(target = "createdDate", expression = "java(java.time.LocalDateTime.now())")
  ExamQuestion requestToEntity(ExamQuestionRequest request);

  ExamQuestionResponse toExamResponse(ExamQuestionRequest examQuestionRequest);

  @Mapping(source = "question.uid", target = "questionUid")
  @Mapping(target = "remainingQuestion", expression = "java(remainingQuestions.size() - 1)")
  GetQuestionResponse questionEntityToResponse(
      Question question, List<ExamQuestion> remainingQuestions);
}
