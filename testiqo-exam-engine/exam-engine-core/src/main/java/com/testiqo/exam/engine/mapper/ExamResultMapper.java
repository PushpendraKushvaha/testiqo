package com.testiqo.exam.engine.mapper;

import com.testiqo.exam.engine.dto.request.CandidateRequest;
import com.testiqo.exam.engine.dto.request.UpdateExamResultRequest;
import com.testiqo.exam.engine.dto.response.CalculateResultResponse;
import com.testiqo.exam.engine.dto.response.CandidateDetailResponse;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetails;
import com.testiqo.exam.engine.dto.response.ExamResultResponse;
import com.testiqo.exam.engine.entity.ExamResult;
import com.testiqo.exam.engine.projection.DomainWiseExamSummary;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ExamResultMapper {

  @Mapping(target = "uid", expression = "java(java.util.UUID.randomUUID().toString())")
  ExamResult toEntity(CandidateRequest request);

  @Mapping(target = "examCode", source = "exam.examCode")
  CandidateDetailResponse toModel(ExamResult examResult);

  @Mapping(target = "startTime", expression = "java(java.time.LocalDateTime.now())")
  ExamResult updateRequestToEntity(UpdateExamResultRequest request);

  CalculateResultResponse entityToCalculateResponse(ExamResult examResult);

  @Mapping(target = "total", source = "exams")
  DomainWiseExamDetails toDomainWiseExamDetails(DomainWiseExamSummary domainWiseExamSummary);

  List<DomainWiseExamDetails> toDomainWiseExamDetailList(
      List<DomainWiseExamSummary> domainWiseExamSummary);

  @Mapping(target = "correct", source = "correctAnswer")
  @Mapping(target = "incorrect", source = "inCorrectAnswer")
  @Mapping(source = "examResult.exam.examCode", target = "examCode")
  @Mapping(source = "examResult.exam.domain.name", target = "domain")
  ExamResultResponse toResponse(ExamResult examResult, long correctAnswer, long inCorrectAnswer);
}
