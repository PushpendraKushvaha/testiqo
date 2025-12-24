package com.testiqo.exam.engine.controller;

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
import com.testiqo.exam.engine.handler.ExamResultHandler;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/result")
public class ExamResultController {

  private final ExamResultHandler handler;

  ExamResultController(final ExamResultHandler handler) {
    this.handler = handler;
  }

  @PostMapping
  public BaseResponse<CandidateDetailResponse> saveCandidate(
      @Valid @RequestBody CandidateRequest request) {
    return handler.saveCandidate(request);
  }

  @GetMapping("/{uid}")
  public BaseResponse<ExamResultResponse> examViewResults(@PathVariable String uid) {
    return handler.examViewResults(uid);
  }

  @PutMapping("/agree")
  public BaseResponse<Void> update(@Valid @RequestBody UpdateExamResultRequest request) {
    return handler.update(request);
  }

  @PutMapping
  public BaseResponse<CalculateResultResponse> calculateResult(
      @Valid @RequestBody CalculateResultRequest request) {
    return handler.calculateResult(request);
  }

  @GetMapping("/monthly-wise-details")
  public BaseResponse<List<DomainWiseExamDetails>> getDomainWiseExamConductSummary() {
    return handler.getDomainWiseExamConductSummary();
  }

  @GetMapping("/exam-concluded")
  public BaseResponse<DomainWiseExamDetailsResponse> getDomainWiseExamCount() {
    return handler.getExamResultPerDomain();
  }

  @GetMapping("/success-ratio")
  public BaseResponse<ExamSuccessRatioResponse> getExamSuccessRation() {
    return handler.getExamSuccessRatio();
  }

  @PostMapping("/filter")
  public PageBaseResponse<List<ExamResultResponse>> getResultByFilter(
      @RequestBody ResultFilterRequest resultFilterRequest) {
    return handler.getResultByFilter(resultFilterRequest);
  }
}
