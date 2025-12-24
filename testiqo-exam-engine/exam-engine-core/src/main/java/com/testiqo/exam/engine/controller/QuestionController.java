package com.testiqo.exam.engine.controller;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.PageBaseResponse;
import com.testiqo.exam.engine.dto.request.QuestionFilterRequest;
import com.testiqo.exam.engine.dto.request.QuestionRequest;
import com.testiqo.exam.engine.dto.request.UpdateQuestionRequest;
import com.testiqo.exam.engine.dto.response.QuestionResponse;
import com.testiqo.exam.engine.dto.response.QuestionSummaryResponse;
import com.testiqo.exam.engine.dto.response.QuestionsResponse;
import com.testiqo.exam.engine.handler.QuestionHandler;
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
@RequestMapping("/api/question")
public class QuestionController {

  private final QuestionHandler questionHandler;

  QuestionController(final QuestionHandler questionHandler) {
    this.questionHandler = questionHandler;
  }

  @PostMapping()
  public BaseResponse<QuestionResponse> save(@Valid @RequestBody QuestionRequest request) {
    return questionHandler.save(request);
  }

  @PutMapping()
  public BaseResponse<QuestionResponse> update(@Valid @RequestBody UpdateQuestionRequest request) {
    return questionHandler.update(request);
  }

  @GetMapping("/{uid}")
  public BaseResponse<QuestionResponse> getByUid(@PathVariable String uid) {
    return questionHandler.getByUid(uid);
  }

  @PatchMapping("/{uid}")
  public BaseResponse<Void> delete(@PathVariable String uid) {
    return questionHandler.delete(uid);
  }

  @GetMapping()
  public BaseResponse<List<QuestionsResponse>> fetchAll() {
    return questionHandler.fetchAll();
  }

  @PostMapping("/filter")
  public PageBaseResponse<List<QuestionsResponse>> fetchByFilter(
      @Valid @RequestBody QuestionFilterRequest questionRequest) {
    return questionHandler.fetchByFilter(questionRequest);
  }

  @GetMapping("/question-summary")
  public BaseResponse<QuestionSummaryResponse> getQuestionSummary() {
    return questionHandler.getDomainAndTopicWiseQuestionSummary();
  }
}
