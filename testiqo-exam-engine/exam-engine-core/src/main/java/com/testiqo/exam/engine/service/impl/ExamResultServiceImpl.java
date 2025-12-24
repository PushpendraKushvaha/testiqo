package com.testiqo.exam.engine.service.impl;

import com.testiqo.exam.engine.dto.request.CalculateResultRequest;
import com.testiqo.exam.engine.dto.request.ResultFilterRequest;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetails;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetailsResponse;
import com.testiqo.exam.engine.dto.response.DomainWiseExamSuccessRatio;
import com.testiqo.exam.engine.dto.response.ExamResultResponse;
import com.testiqo.exam.engine.dto.response.ExamSuccessRatioResponse;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamResult;
import com.testiqo.exam.engine.entity.ExamQuestionAnswers;
import com.testiqo.exam.engine.entity.ExamResultQuestion;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.entity.QuestionMcq;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.mapper.ExamResultMapper;
import com.testiqo.exam.engine.mapper.ExamResultQuestionMapper;
import com.testiqo.exam.engine.projection.DomainWiseExamDetailsProjection;
import com.testiqo.exam.engine.projection.DomainWiseExamSummary;
import com.testiqo.exam.engine.projection.DomainWiseSuccessRatio;
import com.testiqo.exam.engine.repository.ExamQuestionAnswersRepository;
import com.testiqo.exam.engine.repository.ExamResultQuestionRepository;
import com.testiqo.exam.engine.repository.ExamResultRepository;
import com.testiqo.exam.engine.service.ExamResultService;
import com.testiqo.exam.engine.service.ExamService;
import com.testiqo.exam.engine.service.QuestionService;
import com.testiqo.exam.engine.specification.ResultSpecification;
import com.testiqo.exam.engine.utils.Constant;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class ExamResultServiceImpl implements ExamResultService {
  private final Logger log = LoggerFactory.getLogger(ExamResultServiceImpl.class);

  private final ExamResultQuestionRepository examResultQuestionRepository;

  private final ExamQuestionAnswersRepository examQuestionAnswersRepository;
  private final ExamResultRepository repository;

  private final ExamService examService;

  private final QuestionService questionService;

  private final MessageSource messageSource;

  private final ExamResultMapper examResultMapper;

  private ExamResultQuestionMapper examResultQuestionMapper;

  public ExamResultServiceImpl(
      final ExamResultQuestionRepository examResultQuestionRepository,
      final ExamQuestionAnswersRepository examQuestionAnswersRepository,
      final ExamResultRepository repository,
      final ExamService examService,
      final QuestionService questionService,
      final MessageSource messageSource,
      final ExamResultMapper examResultMapper,
      final ExamResultQuestionMapper examResultQuestionMapper) {
    this.examResultQuestionRepository = examResultQuestionRepository;
    this.examQuestionAnswersRepository = examQuestionAnswersRepository;
    this.repository = repository;
    this.examService = examService;
    this.questionService = questionService;
    this.messageSource = messageSource;
    this.examResultMapper = examResultMapper;
    this.examResultQuestionMapper = examResultQuestionMapper;
  }

  @Override
  public ExamResult save(ExamResult examResult) {
    Exam exam = examService.findByExamCode(examResult.getExam().getExamCode());
    log.debug("Exam retrieved with exam code '{}' - Exam: {}", exam.getExamCode(), exam);
    examResult.setExam(exam);
    examResult.setMarks(0d);
    return repository.save(examResult);
  }

  @Override
  public ExamResult calculateResult(CalculateResultRequest request) {
    ExamResult examResult = findByUid(request.uid());
    log.debug("Exam result retrieved with UID: {},{}", request.uid(), examResult);
    Question question = questionService.findByUid(request.questionUid());

    if (!request.skipped()) {
      ExamQuestionAnswers examQuestionAnswers = createExamResultDetails(question, request);

      Optional<QuestionMcq> optionalQuestionMcq =
              question.getQuestionMcq().stream()
                      .filter(
                              questionMcq ->
                                      questionMcq.isAnswer()
                                              && Objects.equals(questionMcq.getUid(), request.optionUid()))
                      .findAny();

      var totalMarks = 0d;

      if (request.submitted() && totalMarks >= examResult.getExam().getPassMarks()) {
        examResult.setPassed(true);
      }

      if (optionalQuestionMcq.isPresent()) {
        totalMarks = examResult.getMarks() + question.getMarks();
        examResult.setMarks(totalMarks);
        examQuestionAnswers.setCorrect(true);
      }
      examQuestionAnswers.setQuestionNo(request.questionNo());


//      List<ExamQuestionAnswers> existingExamQuestionAnswers = examQuestionAnswersRepository.findAll().;
      List<ExamQuestionAnswers> existingExamQuestionAnswers = examResult.getExamResultQuestions().get(0).
              getExamQuestionAnswers();
      existingExamQuestionAnswers.add(examQuestionAnswers);

//      examResult.setExamResultQuestions(existingExamResultQuestions);saveIntoExamResultQuestion(request);
    } else {
      saveIntoExamResultQuestion(request);
    }

    log.debug("Saving updated exam result: {}", examResult);
    return repository.save(examResult);
  }

  public void saveIntoExamResultQuestion(CalculateResultRequest request) {
    ExamResult examResult = repository.findByUid(request.uid());
    Question question = questionService.findByUid(request.questionUid());

    List<ExamResultQuestion> existingExamResultQuestions = examResult.getExamResultQuestions();
    ExamResultQuestion examResultQuestions = examResultQuestionMapper.toEntity(question, request);
    examResultQuestions.setQuestionNo(request.questionNo());
    existingExamResultQuestions.add(examResultQuestions);
    examResult.setExamResultQuestions(existingExamResultQuestions);
  }

  @Override
  public ExamSuccessRatioResponse getExamSuccessRatio() {
    AtomicInteger totalCount = new AtomicInteger(0);
    AtomicInteger totalPass = new AtomicInteger(0);
    double totalPassRatio = 0;

    List<DomainWiseSuccessRatio> domainWiseSuccessRatios = repository.getDomainWiseSuccessRatio();
    List<DomainWiseExamSuccessRatio> domainWiseExamSuccessRatio =
        domainWiseSuccessRatios.stream()
            .map(
                domainWiseSuccessRatio -> {
                  totalCount.set(totalCount.get() + domainWiseSuccessRatio.getTotalCount());
                  totalPass.set(totalPass.get() + domainWiseSuccessRatio.getTotalPass());
                  return new DomainWiseExamSuccessRatio(
                      domainWiseSuccessRatio.getDomain(),
                      domainWiseSuccessRatio.getTotalCount(),
                      domainWiseSuccessRatio.getTotalPass(),
                      domainWiseSuccessRatio.getTotalFail(),
                      domainWiseSuccessRatio.getPassPercentage(),
                      domainWiseSuccessRatio.getFailPercentage());
                })
            .toList();
    totalPassRatio = (totalPass.doubleValue() / totalCount.doubleValue()) * 100;
    return new ExamSuccessRatioResponse(totalPassRatio, domainWiseExamSuccessRatio);
  }

  @Override
  public Page<ExamResult> getExamResultByFilter(ResultFilterRequest resultFilterRequest) {
    Pageable paging = PageRequest.of(resultFilterRequest.page(), resultFilterRequest.size());
    return repository.findAll(new ResultSpecification(resultFilterRequest), paging);
  }

  @Override
  public long getCorrectAnsCount(ExamResult examResult) {
    List<ExamResultQuestion> examResultQuestions = examResult.getExamResultQuestions();
    for (ExamResultQuestion examResultQuestion : examResultQuestions) {
      examResultQuestion.getExamQuestionAnswers().stream().filter(ExamQuestionAnswers::isCorrect).count();
    }
    return 0;
  }

  @Override
  public long getInCorrectAnsCount(ExamResult examResult) {
    List<ExamResultQuestion> examResultQuestions = examResult.getExamResultQuestions();
    for (ExamResultQuestion examResultQuestion : examResultQuestions) {
      examResultQuestion.getExamQuestionAnswers().stream().filter(ExamQuestionAnswers::isCorrect).count();
    }
    return 0;
  }

  @Override
  public void update(ExamResult result) {
    repository.updateByUid(result.getUid(), result.getStartTime(), result.isAgree());
  }

  @Override
  public ExamResult findByUid(String uid) {
    ExamResult examResult = repository.findByUid(uid);
    log.debug("Exam Result fetched for UID: '{}', ExamResult: {}", uid, examResult);
    if (examResult == null) {
      throw new TestiqoException(
          ResultCode.EXAM_CODE_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.error.not.found",
              new String[] {Constant.QUESTION_OPTION_OR_EXAM_RESULT},
              Locale.getDefault()));
    }
    return examResult;
  }

  @Override
  public ExamResultResponse getExamViewResults(String uid) {
    ExamResult examResult = findByUid(uid);
    return examResultMapper.toResponse(
        examResult, getCorrectAnsCount(examResult), getInCorrectAnsCount(examResult));
  }

  private ExamQuestionAnswers createExamResultDetails(
      Question question, CalculateResultRequest request) {
    ExamQuestionAnswers examQuestionAnswers = new ExamQuestionAnswers();
    examQuestionAnswers.setUid(UUID.randomUUID().toString());
    examQuestionAnswers.setQuestion(question);
    examQuestionAnswers.setAnswer(request.optionUid());
    examQuestionAnswers.setQuestionNo(request.questionNo());
    return examQuestionAnswers;
  }

  @Override
  public List<DomainWiseExamSummary> getDomainWiseExamConductSummary() {
    return repository.getDomainWiseTotalExams();
  }

  @Override
  public DomainWiseExamDetailsResponse getExamResultPerDomain() {
    List<DomainWiseExamDetailsProjection> examProjections =
        repository.countExamsAndExamResultsPerDomain();
    int totalExamsConducted = 0;
    List<DomainWiseExamDetails> examDetailsList = new ArrayList<>();
    for (DomainWiseExamDetailsProjection domainWiseExam : examProjections) {
      totalExamsConducted += domainWiseExam.getTotalExams();
      examDetailsList.add(
          new DomainWiseExamDetails(domainWiseExam.getDomain(), domainWiseExam.getTotalExams()));
    }
    return new DomainWiseExamDetailsResponse(totalExamsConducted, examDetailsList);
  }
}
