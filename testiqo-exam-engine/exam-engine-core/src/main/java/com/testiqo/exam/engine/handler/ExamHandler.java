package com.testiqo.exam.engine.handler;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.PageBaseResponse;
import com.testiqo.exam.engine.dto.request.ExamFilterRequest;
import com.testiqo.exam.engine.dto.request.ExamRequest;
import com.testiqo.exam.engine.dto.request.UpdateExamRequest;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetailsResponse;
import com.testiqo.exam.engine.dto.response.ExamResponse;
import com.testiqo.exam.engine.dto.response.ViewExamResponse;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.mapper.ExamMapper;
import com.testiqo.exam.engine.service.ExamService;
import com.testiqo.exam.engine.utils.Constant;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

@Service
public class ExamHandler {
  private final Logger log = LoggerFactory.getLogger(ExamHandler.class);

  private final ExamService examService;

  private final ExamMapper examMapper;

  private final MessageSource messageSource;

  ExamHandler(
      final ExamService examService,
      final ExamMapper examMapper,
      final MessageSource messageSource) {
    this.examService = examService;
    this.examMapper = examMapper;
    this.messageSource = messageSource;
  }

  public BaseResponse<ExamResponse> save(ExamRequest examRequest) {
    Exam exam = examService.save(examMapper.requestToEntity(examRequest));
    ExamResponse response = examMapper.entityToResponse(exam);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.saved.response",
            new String[] {Constant.EXAM, examRequest.name()},
            Locale.getDefault()),
        response);
  }

  public BaseResponse<ExamResponse> update(UpdateExamRequest examRequest) {
    Exam exam = examService.update(examMapper.updateRequestToEntity(examRequest));
    ExamResponse response = examMapper.entityToResponse(exam);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.updated.response",
            new String[] {Constant.EXAM, examRequest.name()},
            Locale.getDefault()),
        response);
  }

  public BaseResponse<Void> delete(String uid) {
    examService.delete(uid);
    log.debug("Exam with UID '{}' is deleted successfully", uid);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.deleted.response",
            new String[] {Constant.EXAM},
            Locale.getDefault()));
  }

  public BaseResponse<ExamResponse> getByUid(String uid) {
    Exam exam = examService.findByUid(uid);
    ExamResponse examResponse = examMapper.entityToResponse(exam);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        examResponse);
  }

  public PageBaseResponse<List<ExamResponse>> getByFilter(ExamFilterRequest examRequest) {
    Page<Exam> exams = examService.getByFilter(examRequest);
    if (!CollectionUtils.isEmpty(exams.getContent())) {
      List<ExamResponse> examResponses = examMapper.toListModel(exams.getContent());
      return new PageBaseResponse<>(
          ResultCode.SUCCESS.getValue(),
          messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
          exams.getTotalElements(),
          exams.getTotalPages(),
          exams.getNumber(),
          examResponses);
    }
    return new PageBaseResponse<>(
        ResultCode.EXAM_NOT_FOUND.getValue(),
        messageSource.getMessage(
            "api.no.data.found.for.given.search.criteria", new String[] {}, Locale.getDefault()));
  }

  public BaseResponse<DomainWiseExamDetailsResponse> getDomainWiseExamSummary() {
    DomainWiseExamDetailsResponse response = examService.getDomainWiseExamSummary();
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        response);
  }

  public BaseResponse<ViewExamResponse> getExamDetails(String uid) {
    ViewExamResponse response = examService.getExamDetails(uid);
    if (Objects.isNull(response)) {
      throw new TestiqoException(
          ResultCode.EXAM_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "exam.not.found", new String[] {Constant.EXAM, uid}, Locale.getDefault()));
    }
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.exam.view.response", new String[] {}, Locale.getDefault()),
        response);
  }
}
