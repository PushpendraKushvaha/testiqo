package com.testiqo.exam.engine.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamQuestion;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.entity.QuestionMcq;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.utils.TestConstant;
import com.testiqo.exam.engine.utils.domain.DomainTestData;
import com.testiqo.exam.engine.utils.exam.ExamTestData;
import com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData;
import com.testiqo.exam.engine.utils.question.QuestionTestData;
import com.testiqo.exam.engine.utils.questionMcq.QuestionMcqTestData;
import com.testiqo.exam.engine.utils.topic.TopicTestData;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@ExtendWith(MockitoExtension.class)
@ActiveProfiles(TestConstant.TEST_PROFILE)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ExamQuestionRepositoryTest {
  @Autowired ExamQuestionRepository examQuestionRepository;
  @Autowired QuestionRepository questionRepository;
  @Autowired ExamRepository examRepository;

  @Autowired DomainRepository domainRepository;

  @Autowired TopicRepository topicRepository;

  private Exam exam;
  private List<ExamQuestion> examQuestionList;

  @BeforeEach
  void setup() {
    Domain domain = DomainTestData.createDomainData();
    Topic topic = TopicTestData.createTopic(domain);
    List<QuestionMcq> questionMcq = QuestionMcqTestData.createMcq();
    Question question = QuestionTestData.createQuestion(domain, topic, questionMcq);
    exam = ExamTestData.createExamData(domain);
    examQuestionList = ExamQuestionTestData.createExamQuestionListData(exam, question);

    domainRepository.save(domain);
    topicRepository.save(topic);
    examRepository.save(exam);
    questionRepository.save(question);
  }

  @Test
  void findAllQuestionsByExam() {
    examQuestionRepository.saveAll(examQuestionList);
    final var result = examQuestionRepository.findAllQuestionsByExam(exam);
    assertEquals(2, result.size());
  }

  @Test
  void findByExamCode() {
    String examCode = "EXAM123";
    examQuestionRepository.save(examQuestionList.get(0));
    final var result = examQuestionRepository.findByExamCode(examCode);
    assertEquals(examCode, result.get(0).getExam().getExamCode());
  }

  @Test
  void deleteByExam() {
    examQuestionRepository.deleteByExam(exam);
    assertEquals(0, examQuestionRepository.findAll().size());
  }

  @Test
  void saveAll() {
    final var result = examQuestionRepository.saveAll(examQuestionList);
    assertEquals(2, result.size());
  }
}
