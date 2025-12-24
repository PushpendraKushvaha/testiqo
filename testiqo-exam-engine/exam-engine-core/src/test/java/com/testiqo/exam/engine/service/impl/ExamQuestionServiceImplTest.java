package com.testiqo.exam.engine.service.impl;

import static com.testiqo.exam.engine.utils.exam.ExamTestData.exam;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.examQuestionList;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.examQuestionRequest;
import static com.testiqo.exam.engine.utils.examReuslt.ExamResultTestData.examResult;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.createGetQuestionResponse;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.questionList;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.questionUids;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.testiqo.exam.engine.entity.ExamQuestion;
import com.testiqo.exam.engine.mapper.ExamQuestionMapper;
import com.testiqo.exam.engine.repository.ExamQuestionRepository;
import com.testiqo.exam.engine.service.ExamResultService;
import com.testiqo.exam.engine.service.ExamService;
import com.testiqo.exam.engine.service.QuestionService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.context.MessageSource;

@ExtendWith(MockitoExtension.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ExamQuestionServiceImplTest {

  @InjectMocks ExamQuestionServiceImpl examQuestionService;
  @Mock ExamService examService;
  @Mock QuestionService questionsService;
  @Mock ExamResultService examResultService;
  @Mock ExamQuestionRepository examQuestionRepository;
  @Mock ExamQuestionMapper examQuestionMapper;
  @Mock MessageSource messageSource;
  @Captor private ArgumentCaptor<List<ExamQuestion>> examQuestionListCaptor;

  @Test
  void save() {
    when(questionsService.findAllByUidIn(questionUids())).thenReturn(questionList);
    when(examService.findByUid(anyString())).thenReturn(exam);
    when(examQuestionRepository.saveAll(anyList())).thenReturn(examQuestionList);
    examQuestionService.save(examQuestionRequest);
    verify(examService).findByUid(examQuestionRequest.examUid());
    verify(questionsService).findAllByUidIn(examQuestionRequest.questionUids());
    verify(examQuestionRepository).saveAll(examQuestionListCaptor.capture());

    List<ExamQuestion> capturedExamQuestionList = examQuestionListCaptor.getValue();
    assertEquals(examQuestionList.size(), capturedExamQuestionList.size());
  }

  @Test
  void update() {
    when(examService.findByUid(anyString())).thenReturn(exam);
    when(questionsService.findAllByUidIn(questionUids())).thenReturn(questionList);

    examQuestionService.update(examQuestionRequest);

    verify(examService).findByUid(examQuestionRequest.examUid());
    verify(questionsService).findAllByUidIn(examQuestionRequest.questionUids());
    verify(examQuestionRepository).deleteByExam(exam);
    verify(examQuestionRepository).saveAll(examQuestionListCaptor.capture());

    List<ExamQuestion> capturedExamQuestionList = examQuestionListCaptor.getValue();
    assertEquals(questionList.size(), capturedExamQuestionList.size());
  }

  @Test
  void findQuestionByExam() {
    when(examQuestionRepository.findAllQuestionsByExam(exam)).thenReturn(examQuestionList);
    final var result = examQuestionService.findAllQuestionsByExam(exam);
    assertEquals(examQuestionList.get(0).getUid(), result.get(0).getUid());
  }

  @Test
  void getQuestionByExamCode() {

    String examCode = "EXAM123";
    String examResultUid = "20242ae4-ab89-49d2-8256-5072ad165df1";

    when(examQuestionRepository.findByExamCode(examCode)).thenReturn(examQuestionList);
    when(examResultService.findByUid(examResultUid)).thenReturn(examResult);
    when(examQuestionMapper.questionEntityToResponse(any(), any()))
        .thenReturn(createGetQuestionResponse());

    final var response = examQuestionService.getQuestionByExamCode(examCode, examResultUid);

    assertNotNull(response);
  }
}
