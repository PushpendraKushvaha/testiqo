package com.testiqo.exam.engine.handler;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.ExamQuestionRequest;
import com.testiqo.exam.engine.dto.response.ExamQuestionResponse;
import com.testiqo.exam.engine.dto.response.GetQuestionResponse;
import com.testiqo.exam.engine.entity.ExamQuestion;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.mapper.ExamQuestionMapper;
import com.testiqo.exam.engine.service.ExamQuestionService;
import java.util.List;
import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

@Service
public class ExamQuestionHandler {

  private final ExamQuestionService examQuestionService;

  private final ExamQuestionMapper examQuestionMapper;

  private final MessageSource messageSource;

  ExamQuestionHandler(
      final ExamQuestionService examQuestionService,
      final ExamQuestionMapper examQuestionMapper,
      final MessageSource messageSource) {
    this.examQuestionService = examQuestionService;
    this.examQuestionMapper = examQuestionMapper;
    this.messageSource = messageSource;
  }

  public BaseResponse<ExamQuestionResponse> save(ExamQuestionRequest request) {
    examQuestionService.save(request);
    ExamQuestionResponse examQuestionResponse = examQuestionMapper.toExamResponse(request);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.question.successfully.added.exam.response", new String[] {}, Locale.getDefault()),
        examQuestionResponse);
  }

  public BaseResponse<ExamQuestionResponse> update(ExamQuestionRequest request) {
    examQuestionService.update(request);
    ExamQuestionResponse examQuestionResponse = examQuestionMapper.toExamResponse(request);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.question.successfully.added.exam.response", new String[] {}, Locale.getDefault()),
        examQuestionResponse);
  }

  public BaseResponse<List<ExamQuestionResponse>> getQuestionByUid(String examUid) {
    List<ExamQuestion> examQuestions = examQuestionService.getAllQuestionByExamUid(examUid);

    List<ExamQuestionResponse> examQuestionResponses =
        examQuestionMapper.examQuestionToResponse(examQuestions);

    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        examQuestionResponses);
  }

  public BaseResponse<GetQuestionResponse> getQuestionByExamCode(
      String examCode, String examResultUid) {
    GetQuestionResponse questionResponse =
        examQuestionService.getQuestionByExamCode(examCode, examResultUid);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        questionResponse);
  }
}
