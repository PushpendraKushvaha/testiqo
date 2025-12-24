package com.testiqo.exam.engine.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.entity.QuestionMcq;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.utils.TestConstant;
import com.testiqo.exam.engine.utils.domain.DomainTestData;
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
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@ExtendWith(MockitoExtension.class)
@ActiveProfiles(TestConstant.TEST_PROFILE)
@AutoConfigureTestDatabase(replace = Replace.NONE)
class QuestionRepositoryTest {
  @Autowired QuestionRepository questionRepository;
  @Autowired DomainRepository domainRepository;
  @Autowired TopicRepository topicRepository;

  private Question question;
  private Question secondQuestion;

  @BeforeEach
  void addTestRecord() {
    Domain domain = DomainTestData.createDomainData();
    Topic topic = TopicTestData.createTopic(domain);
    List<QuestionMcq> questionMcq = QuestionMcqTestData.createMcq();
    question = QuestionTestData.createQuestion(domain, topic, questionMcq);
    secondQuestion = QuestionTestData.createSecondQuestion(domain, topic, questionMcq);

    domainRepository.save(domain);
    topicRepository.save(topic);
    questionRepository.save(question);
  }

  @Test
  void findByUid() {
    final var result = questionRepository.findByUid(question.getUid());
    assertEquals("Java", result.getQuestion());
  }

  @Test
  void findByUidNonExistentUid() {
    final var result = questionRepository.findByUid("1394c5d5-9c32-45eb-9664-d4bd7f085fa7");
    assertNull(result);
  }

  @Test
  void save() {
    final var result = questionRepository.save(question);
    assertEquals("Java", result.getQuestion());
  }

  @Test
  void findAll() {
    questionRepository.save(question);
    questionRepository.save(secondQuestion);

    final var result = questionRepository.findAll();
    assertEquals("Java", result.get(0).getQuestion());
  }

  @Test
  void findAllWhenEmptyDatabase() {
    questionRepository.deleteAll();
    final var result = questionRepository.findAll();
    assertTrue(result.isEmpty());
  }
}
