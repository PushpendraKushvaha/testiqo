package com.testiqo.exam.engine.service.impl;

import com.testiqo.exam.engine.dto.request.ExamFilterRequest;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetails;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetailsResponse;
import com.testiqo.exam.engine.dto.response.ViewExamResponse;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamQuestion;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.mapper.QuestionsMapper;
import com.testiqo.exam.engine.repository.ExamRepository;
import com.testiqo.exam.engine.service.DomainService;
import com.testiqo.exam.engine.service.ExamQuestionService;
import com.testiqo.exam.engine.service.ExamService;
import com.testiqo.exam.engine.specification.ExamSpecification;
import com.testiqo.exam.engine.utils.Constant;
import com.testiqo.exam.engine.utils.ExamEngineUtils;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class ExamServiceImpl implements ExamService {
  private final Logger log = LoggerFactory.getLogger(ExamServiceImpl.class);

  private final ExamRepository examRepository;

  private final DomainService domainService;

  private final MessageSource messageSource;

  private final ExamQuestionService examQuestionService;

  private final QuestionsMapper questionsMapper;

  ExamServiceImpl(
      final ExamRepository examRepository,
      final DomainService domainService,
      final MessageSource messageSource,
      final @Lazy ExamQuestionService examQuestionService,
      final QuestionsMapper questionsMapper) {
    this.examRepository = examRepository;
    this.domainService = domainService;
    this.messageSource = messageSource;
    this.examQuestionService = examQuestionService;
    this.questionsMapper = questionsMapper;
  }

  @Override
  public Exam save(Exam exam) {
    Domain domain = domainService.findByUid(exam.getDomain().getUid());
    log.debug("Domain fetched for UID: '{}', Domain: {}", exam.getDomain().getUid(), domain);
    exam.setExamCode(ExamEngineUtils.generateExamCode(domain.getName()));
    exam.setDomain(domain);
    return examRepository.save(exam);
  }

  @Override
  public Exam update(Exam exam) {
    Exam dbExam = findByUid(exam.getUid());
    Domain domain = domainService.findByUid(dbExam.getDomain().getUid());
    log.debug("Domain fetched for UID: '{}', Domain: {}", dbExam.getDomain().getUid(), domain);
    exam.setDomain(domain);
    exam.setExamCode(dbExam.getExamCode());
    exam.setCreatedDate(dbExam.getCreatedDate());
    exam.setId(dbExam.getId());

    return examRepository.save(exam);
  }

  @Override
  public void delete(String uid) {
    Exam exam = findByUid(uid);
    log.debug("Exam fetched for UID: '{}', Exam: {}", uid, exam);
    if (Objects.isNull(exam)) {
      throw new TestiqoException(
          ResultCode.EXAM_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.no.data.found", new String[] {Constant.EXAM}, Locale.getDefault()));
    }
    exam.setDeleted(true);
    save(exam);
  }

  @Override
  public Exam findByUid(String uid) {
    Exam exam = examRepository.findByUid(uid);
    log.debug("Exam fetched for UID: '{}', Exam: {}", uid, exam);
    if (Objects.isNull(exam)) {
      throw new TestiqoException(
          ResultCode.EXAM_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "exam.not.found", new String[] {Constant.EXAM, uid}, Locale.getDefault()));
    }
    return exam;
  }

  @Override
  public Page<Exam> getByFilter(ExamFilterRequest examRequest) {
    Pageable paging = PageRequest.of(examRequest.page(), getSize(examRequest));
    return examRepository.findAll(new ExamSpecification(examRequest), paging);
  }

  private static int getSize(ExamFilterRequest examFilterRequest) {
    return examFilterRequest.size() <= 0 ? 5 : examFilterRequest.size();
  }

  @Override
  public Exam findByExamCode(String examCode) {
    Exam exam = examRepository.findByExamCode(examCode);
    log.debug("Exam fetched for examCode: '{}', Exam: {}", examCode, exam);
    if (Objects.isNull(exam)) {
      throw new TestiqoException(
          ResultCode.EXAM_CODE_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.error.not.found", new String[] {Constant.EXAM_CODE}, Locale.getDefault()));
    }
    return exam;
  }

  @Override
  public DomainWiseExamDetailsResponse getDomainWiseExamSummary() {
    List<Exam> examList = examRepository.findAll();
    // Grouping exams by domain
    Map<Domain, List<Exam>> examsByDomain =
        examList.stream().collect(Collectors.groupingBy(Exam::getDomain));

    List<DomainWiseExamDetails> summary =
        examsByDomain.entrySet().stream()
            .map(
                entry ->
                    new DomainWiseExamDetails(entry.getKey().getName(), entry.getValue().size()))
            .toList();
    return new DomainWiseExamDetailsResponse(examList.size(), summary);
  }

  @Override
  public ViewExamResponse getExamDetails(String uid) {
    Exam exam = findByUid(uid);
    log.debug("Exam fetched for UID: '{}', Exam: {}", uid, exam);
    List<ExamQuestion> examQuestionList = examQuestionService.findAllQuestionsByExam(exam);
    log.debug("Exam questions: {}", examQuestionList.size());
    List<Question> questions = examQuestionList.stream().map(ExamQuestion::getQuestion).toList();
    return questionsMapper.toResponse(exam, questions);
  }
}
