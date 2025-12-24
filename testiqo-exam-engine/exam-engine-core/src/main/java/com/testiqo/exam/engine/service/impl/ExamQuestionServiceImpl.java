package com.testiqo.exam.engine.service.impl;

import com.testiqo.exam.engine.dto.request.ExamQuestionRequest;
import com.testiqo.exam.engine.dto.response.GetQuestionResponse;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamQuestion;
import com.testiqo.exam.engine.entity.ExamResult;
import com.testiqo.exam.engine.entity.ExamResultQuestion;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.mapper.ExamQuestionMapper;
import com.testiqo.exam.engine.repository.ExamQuestionRepository;
import com.testiqo.exam.engine.service.ExamQuestionService;
import com.testiqo.exam.engine.service.ExamResultService;
import com.testiqo.exam.engine.service.ExamService;
import com.testiqo.exam.engine.service.QuestionService;
import com.testiqo.exam.engine.utils.Constant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Collectors;

@Transactional
@Service
public class ExamQuestionServiceImpl implements ExamQuestionService {
  private final Logger log = LoggerFactory.getLogger(ExamQuestionServiceImpl.class);

  private final ExamQuestionRepository examQuestionRepository;
  private final ExamService examService;
  private final QuestionService questionsService;
  private final MessageSource messageSource;
  private final ExamResultService examResultService;
  private final ExamQuestionMapper examQuestionMapper;

  ExamQuestionServiceImpl(
      final ExamQuestionRepository examQuestionRepository,
      final ExamService examService,
      final QuestionService questionService,
      final MessageSource messageSource,
      final ExamResultService examResultService,
      final ExamQuestionMapper examQuestionMapper) {
    this.examQuestionRepository = examQuestionRepository;
    this.examService = examService;
    this.questionsService = questionService;
    this.messageSource = messageSource;
    this.examResultService = examResultService;
    this.examQuestionMapper = examQuestionMapper;
  }

  @Override
  public void save(ExamQuestionRequest request) {
    Exam exam = examService.findByUid(request.examUid());
    log.debug("Exam fetched for UID:{},{}", request.examUid(), exam);
    List<Question> questions = findQuestionByUidIn(request.questionUids());
    log.debug("Fetched questions:{} ", questions.size());
    List<ExamQuestion> examQuestionList = new ArrayList<>();
    questions.forEach(question -> examQuestionList.add(generateExamQuestion(exam, question)));
    examQuestionRepository.saveAll(examQuestionList);
  }

  @Override
  public void update(ExamQuestionRequest request) {
    Exam exam = examService.findByUid(request.examUid());
    List<Question> questions = findQuestionByUidIn(request.questionUids());
    log.debug("Fetched questions:{} ", questions.size());
    examQuestionRepository.deleteByExam(exam);

    List<ExamQuestion> examQuestionList = new ArrayList<>();
    questions.forEach(question -> examQuestionList.add(generateExamQuestion(exam, question)));
    examQuestionRepository.saveAll(examQuestionList);
  }

  @Override
  public List<ExamQuestion> findAllQuestionsByExam(Exam exam) {
    return examQuestionRepository.findAllQuestionsByExam(exam);
  }

  public List<Question> findQuestionByUidIn(List<String> questionUids) {
    List<Question> questions = questionsService.findAllByUidIn(questionUids);
    log.debug("Fetched questions:{} ", questions.size());
    if (CollectionUtils.isEmpty(questions)) {
      throw new TestiqoException(
          ResultCode.QUESTION_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.error.not.found", new String[] {Constant.QUESTION}, Locale.getDefault()));
    }
    return questions;
  }

  public ExamQuestion generateExamQuestion(Exam exam, Question question) {
    ExamQuestion examQuestion = new ExamQuestion();
    examQuestion.setExam(exam);
    examQuestion.setUid(UUID.randomUUID().toString());
    examQuestion.setCreatedDate(LocalDateTime.now());
    examQuestion.setQuestion(question);
    return examQuestion;
  }

  @Override
  public GetQuestionResponse getQuestionByExamCode(String examCode, String examResultUid) {
    List<ExamQuestion> examQuestions = examQuestionRepository.findByExamCode(examCode);
    log.debug("Fetched exam questions: {}", examQuestions.size());

    ExamResult examResult = examResultService.findByUid(examResultUid);
    log.debug("Exam result fetched for UID '{}': {}", examResultUid, examResult);

    List<ExamResultQuestion> examResultDetails = examResult.getExamResultQuestions();
    List<Question> questions;
    List<ExamQuestion> remainingQuestions = new ArrayList<>();
    if (!examResultDetails.isEmpty()) {
      questions = examResultDetails.stream().map(ExamResultQuestion::getQuestion).toList();
      remainingQuestions =
          examQuestions.stream()
              .filter(examQuestion -> !questions.contains(examQuestion.getQuestion()))
              .collect(Collectors.toList());
    }
    if (examResultDetails.isEmpty()) {
      remainingQuestions = examQuestions;
    }
    Collections.shuffle(remainingQuestions);
    ExamQuestion examQuestion =
        remainingQuestions.stream()
            .findAny()
            .orElseThrow(
                () ->
                    new TestiqoException(
                        ResultCode.EXAM_QUESTION_NOT_FOUND.getValue(),
                        messageSource.getMessage(
                            "api.error.not.found",
                            new String[] {Constant.EXAM_QUESTION},
                            Locale.getDefault())));
    Collections.shuffle(examQuestion.getQuestion().getQuestionMcq());
    return examQuestionMapper.questionEntityToResponse(
        examQuestion.getQuestion(), remainingQuestions);
  }

  @Override
  public List<ExamQuestion> getAllQuestionByExamUid(String examUid) {
    Exam exam = examService.findByUid(examUid);
    log.debug("Exam fetched with for UID '{}': {}", examUid, exam);
    return findAllQuestionsByExam(exam);
  }
}
