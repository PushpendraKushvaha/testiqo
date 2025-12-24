package com.testiqo.exam.engine.handler;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.PageBaseResponse;
import com.testiqo.exam.engine.dto.request.QuestionFilterRequest;
import com.testiqo.exam.engine.dto.request.QuestionMcqRequest;
import com.testiqo.exam.engine.dto.request.QuestionRequest;
import com.testiqo.exam.engine.dto.request.UpdateQuestionRequest;
import com.testiqo.exam.engine.dto.response.QuestionResponse;
import com.testiqo.exam.engine.dto.response.QuestionSummaryResponse;
import com.testiqo.exam.engine.dto.response.QuestionsResponse;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.enums.QuestionTypeEnum;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.mapper.QuestionsMapper;
import com.testiqo.exam.engine.service.QuestionService;
import com.testiqo.exam.engine.utils.Constant;
import java.util.List;
import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

@Service
public class QuestionHandler {

  private final QuestionService questionService;

  private final QuestionsMapper questionsMapper;

  private final MessageSource messageSource;

  QuestionHandler(
      final QuestionService questionService,
      final QuestionsMapper questionsMapper,
      final MessageSource messageSource) {
    this.questionService = questionService;
    this.questionsMapper = questionsMapper;
    this.messageSource = messageSource;
  }

  public BaseResponse<QuestionResponse> save(QuestionRequest request) {
    validateMCQS(request);
    Question question = questionService.save(questionsMapper.requestToEntity(request));
    QuestionResponse response = questionsMapper.entityToResponse(question);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.saved.response",
            new String[] {Constant.QUESTION, request.question()},
            Locale.getDefault()),
        response);
  }

  private void validateMCQS(QuestionRequest request) {
    if (QuestionTypeEnum.MCQ.equals(request.type())) {
      boolean anyQuestionsTrue =
          request.questionMcq().stream().anyMatch(QuestionMcqRequest::answer);
      if (!anyQuestionsTrue) {
        throw new TestiqoException(
            ResultCode.INVALID_QUESTION_OPTION_REQUEST.getValue(),
            messageSource.getMessage(
                "api.error.invalid.question.mcq", new String[] {}, Locale.getDefault()));
      }
    }
  }

  public BaseResponse<QuestionResponse> update(UpdateQuestionRequest request) {

    Question updatedQuestion = questionService.update(questionsMapper.responseToEntity(request));
    QuestionResponse response = questionsMapper.entityToResponse(updatedQuestion);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.updated.response",
            new String[] {Constant.EXAM, response.question()},
            Locale.getDefault()),
        response);
  }

  public BaseResponse<QuestionResponse> getByUid(String uid) {
    Question question = questionService.findByUid(uid);
    QuestionResponse response = questionsMapper.entityToResponse(question);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        response);
  }

  public BaseResponse<Void> delete(String uid) {
    questionService.delete(uid);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.deleted.response",
            new String[] {Constant.QUESTION},
            Locale.getDefault()));
  }

  public BaseResponse<List<QuestionsResponse>> fetchAll() {
    List<Question> questionList = questionService.fetchAll();
    List<QuestionsResponse> questionsModels = questionsMapper.toModel(questionList);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        questionsModels);
  }

  public PageBaseResponse<List<QuestionsResponse>> fetchByFilter(
      QuestionFilterRequest questionFilterRequest) {
    Page<Question> questionsPage = questionService.fetchByFilter(questionFilterRequest);
    if (!CollectionUtils.isEmpty(questionsPage.getContent())) {
      List<QuestionsResponse> questionsModels = questionsMapper.toModel(questionsPage.getContent());
      return new PageBaseResponse<>(
          ResultCode.SUCCESS.getValue(),
          messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
          questionsPage.getTotalElements(),
          questionsPage.getTotalPages(),
          questionsPage.getNumber(),
          questionsModels);
    }
    return new PageBaseResponse<>(
        ResultCode.QUESTION_NOT_FOUND.getValue(),
        messageSource.getMessage(
            "api.no.data.found.for.given.search.criteria", new String[] {}, Locale.getDefault()));
  }

  public BaseResponse<QuestionSummaryResponse> getDomainAndTopicWiseQuestionSummary() {
    QuestionSummaryResponse response = questionService.getDomainAndTopicWiseQuestionSummary();
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        response);
  }
}
