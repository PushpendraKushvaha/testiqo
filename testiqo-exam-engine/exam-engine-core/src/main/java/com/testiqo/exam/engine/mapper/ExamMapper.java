package com.testiqo.exam.engine.mapper;

import com.testiqo.exam.engine.dto.request.ExamRequest;
import com.testiqo.exam.engine.dto.request.UpdateExamRequest;
import com.testiqo.exam.engine.dto.response.ExamResponse;
import com.testiqo.exam.engine.entity.Exam;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamMapper {

  @Mapping(target = "uid", expression = "java(java.util.UUID.randomUUID().toString())")
  @Mapping(target = "createdDate", expression = "java(java.time.LocalDateTime.now())")
  Exam requestToEntity(ExamRequest request);

  ExamResponse entityToResponse(Exam exam);

  @Mapping(target = "updatedDate", expression = "java(java.time.LocalDateTime.now())")
  Exam updateRequestToEntity(UpdateExamRequest request);

  List<ExamResponse> toListModel(List<Exam> exams);
}
