package com.testiqo.exam.engine.handler;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.PageBaseResponse;
import com.testiqo.exam.engine.dto.request.CalculateResultRequest;
import com.testiqo.exam.engine.dto.request.CandidateRequest;
import com.testiqo.exam.engine.dto.request.ResultFilterRequest;
import com.testiqo.exam.engine.dto.request.UpdateExamResultRequest;
import com.testiqo.exam.engine.dto.response.CalculateResultResponse;
import com.testiqo.exam.engine.dto.response.CandidateDetailResponse;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetails;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetailsResponse;
import com.testiqo.exam.engine.dto.response.ExamResultResponse;
import com.testiqo.exam.engine.dto.response.ExamSuccessRatioResponse;
import com.testiqo.exam.engine.entity.ExamResult;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.mapper.ExamResultMapper;
import com.testiqo.exam.engine.projection.DomainWiseExamSummary;
import com.testiqo.exam.engine.service.ExamResultService;
import com.testiqo.exam.engine.utils.Constant;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class ExamResultHandler {

  private final ExamResultService service;

  private final MessageSource messageSource;

  private final ExamResultMapper mapper;

  ExamResultHandler(
      final ExamResultService service,
      final MessageSource messageSource,
      final ExamResultMapper mapper) {
    this.service = service;
    this.messageSource = messageSource;
    this.mapper = mapper;
  }

  public BaseResponse<CandidateDetailResponse> saveCandidate(CandidateRequest request) {
    ExamResult examResult = mapper.toEntity(request);
    CandidateDetailResponse response = mapper.toModel(service.save(examResult));
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.saved.response",
            new String[] {Constant.CANDIDATE, request.candidate()},
            Locale.getDefault()),
        response);
  }

  public BaseResponse<ExamResultResponse> examViewResults(String uid) {
    ExamResultResponse examResultResponse = service.getExamViewResults(uid);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.exam.result.fetch", new String[] {}, Locale.getDefault()),
        examResultResponse);
  }

  public BaseResponse<Void> update(UpdateExamResultRequest request) {
    ExamResult result = mapper.updateRequestToEntity(request);
    service.update(result);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.updated.response",
            new String[] {Constant.EXAM_RESULT, result.getUid()},
            Locale.getDefault()));
  }

  public BaseResponse<CalculateResultResponse> calculateResult(CalculateResultRequest request) {
    ExamResult examResult = service.calculateResult(request);
    CalculateResultResponse getResultResponse = mapper.entityToCalculateResponse(examResult);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        getResultResponse);
  }

  public BaseResponse<List<DomainWiseExamDetails>> getDomainWiseExamConductSummary() {
    List<DomainWiseExamSummary> domainWiseExamConductSummary =
        service.getDomainWiseExamConductSummary();
    List<DomainWiseExamDetails> response =
        mapper.toDomainWiseExamDetailList(domainWiseExamConductSummary);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        response);
  }

  public BaseResponse<DomainWiseExamDetailsResponse> getExamResultPerDomain() {
    DomainWiseExamDetailsResponse conductedExam = service.getExamResultPerDomain();
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        conductedExam);
  }

  public BaseResponse<ExamSuccessRatioResponse> getExamSuccessRatio() {
    ExamSuccessRatioResponse successRatioResponse = service.getExamSuccessRatio();
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        successRatioResponse);
  }

  public PageBaseResponse<List<ExamResultResponse>> getResultByFilter(
      ResultFilterRequest resultFilterRequest) {
    Page<ExamResult> examsResults = service.getExamResultByFilter(resultFilterRequest);
    List<ExamResultResponse> examResultResponseList =
        examsResults.getContent().stream()
            .map(
                examResult ->
                    mapper.toResponse(
                        examResult,
                        service.getCorrectAnsCount(examResult),
                        service.getInCorrectAnsCount(examResult)))
            .collect(Collectors.toList());
    return new PageBaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        examsResults.getTotalElements(),
        examsResults.getTotalPages(),
        examsResults.getNumber(),
        examResultResponseList);
  }
}
