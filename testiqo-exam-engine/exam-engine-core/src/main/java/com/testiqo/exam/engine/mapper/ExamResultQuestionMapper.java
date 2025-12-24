package com.testiqo.exam.engine.mapper;

import com.testiqo.exam.engine.dto.request.CalculateResultRequest;
import com.testiqo.exam.engine.entity.ExamResultQuestion;
import com.testiqo.exam.engine.entity.Question;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamResultQuestionMapper {
  @Mapping(source = "question", target = "question")
  @Mapping(target = "uid", expression = "java(java.util.UUID.randomUUID().toString())")
  ExamResultQuestion toEntity(Question question, CalculateResultRequest request);
}
