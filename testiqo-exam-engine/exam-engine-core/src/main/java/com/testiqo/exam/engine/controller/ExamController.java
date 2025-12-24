package com.testiqo.exam.engine.controller;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.PageBaseResponse;
import com.testiqo.exam.engine.dto.request.ExamFilterRequest;
import com.testiqo.exam.engine.dto.request.ExamRequest;
import com.testiqo.exam.engine.dto.request.UpdateExamRequest;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetailsResponse;
import com.testiqo.exam.engine.dto.response.ExamResponse;
import com.testiqo.exam.engine.dto.response.ViewExamResponse;
import com.testiqo.exam.engine.handler.ExamHandler;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exam")
public class ExamController {

  private final ExamHandler examHandler;

  ExamController(final ExamHandler examHandler) {
    this.examHandler = examHandler;
  }

  @PostMapping()
  public BaseResponse<ExamResponse> save(@Valid @RequestBody ExamRequest examRequest) {
    return examHandler.save(examRequest);
  }

  @PutMapping()
  public BaseResponse<ExamResponse> update(@Valid @RequestBody UpdateExamRequest examRequest) {
    return examHandler.update(examRequest);
  }

  @PatchMapping("/{uid}")
  public BaseResponse<Void> delete(@PathVariable String uid) {
    return examHandler.delete(uid);
  }

  @GetMapping("/{uid}")
  public BaseResponse<ExamResponse> getByUid(@PathVariable String uid) {
    return examHandler.getByUid(uid);
  }

  @PostMapping("/filter")
  public PageBaseResponse<List<ExamResponse>> getByFilter(
      @Valid @RequestBody ExamFilterRequest examRequest) {
    return examHandler.getByFilter(examRequest);
  }

  @GetMapping("/exam-summary")
  public BaseResponse<DomainWiseExamDetailsResponse> getExamSummary() {
    return examHandler.getDomainWiseExamSummary();
  }

  @GetMapping("/view/{uid}")
  public BaseResponse<ViewExamResponse> getExamDetails(@PathVariable String uid) {
    return examHandler.getExamDetails(uid);
  }
}
