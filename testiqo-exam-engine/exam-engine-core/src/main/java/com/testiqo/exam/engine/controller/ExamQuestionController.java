package com.testiqo.exam.engine.controller;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.ExamQuestionRequest;
import com.testiqo.exam.engine.dto.response.ExamQuestionResponse;
import com.testiqo.exam.engine.dto.response.GetQuestionResponse;
import com.testiqo.exam.engine.handler.ExamQuestionHandler;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exam-question")
public class ExamQuestionController {

  private final ExamQuestionHandler examQuestionHandler;

  ExamQuestionController(final ExamQuestionHandler examQuestionHandler) {
    this.examQuestionHandler = examQuestionHandler;
  }

  @PostMapping
  public BaseResponse<ExamQuestionResponse> save(@RequestBody ExamQuestionRequest request) {
    return examQuestionHandler.save(request);
  }

  @PutMapping
  public BaseResponse<ExamQuestionResponse> update(@RequestBody ExamQuestionRequest request) {
    return examQuestionHandler.update(request);
  }

  @GetMapping("/{examUid}")
  public BaseResponse<List<ExamQuestionResponse>> getByUid(@PathVariable String examUid) {
    return examQuestionHandler.getQuestionByUid(examUid);
  }

  @GetMapping("/exam/{code}/{resultId}")
  public BaseResponse<GetQuestionResponse> getQuestionByExamCode(
      @PathVariable("code") String examCode, @PathVariable("resultId") String examResultUid) {
    return examQuestionHandler.getQuestionByExamCode(examCode, examResultUid);
  }
}
