package com.testiqo.exam.engine.service.impl;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomain;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.createQuestion;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.createQuestionsList;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.question;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.updateQuestionRequest;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.createTopic;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.topic;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.testiqo.exam.engine.dto.request.QuestionFilterRequest;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.repository.QuestionRepository;
import com.testiqo.exam.engine.service.DomainService;
import com.testiqo.exam.engine.service.TopicService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

@ExtendWith(MockitoExtension.class)
@AutoConfigureTestDatabase(replace = Replace.NONE)
class QuestionServiceImplTest {

  @InjectMocks QuestionServiceImpl questionService;
  @Mock DomainService domainService;
  @Mock TopicService topicService;
  @Mock QuestionRepository questionRepository;

  @BeforeEach
  void addTestRecord() {
    domain = createDomain();
    topic = createTopic(domain);
    question = createQuestion();
  }

  @Test
  void save() {
    when(domainService.findByUid(question.getDomain().getUid())).thenReturn(domain);
    when(topicService.findByUid(question.getTopic().getUid())).thenReturn(topic);
    when(questionRepository.save(question)).thenReturn(question);
    final var result = questionService.save(question);
    assertEquals(1, result.getId());
  }

  @Test
  void update() {
    when(questionRepository.findByUid(question.getUid())).thenReturn(question);
    when(questionRepository.save(updateQuestionRequest)).thenReturn(question);
    final var result = questionService.update(updateQuestionRequest);
    assertEquals(1, result.getId());
  }

  @Test
  void findByUid() {
    when(questionRepository.findByUid(question.getUid())).thenReturn(question);
    final var result = questionService.findByUid(question.getUid());
    assertEquals(1, result.getId());
  }

  @Test
  void delete() {
    when(questionRepository.save(question)).thenReturn(question);
    when(questionRepository.findByUid(question.getUid())).thenReturn(question);
    questionService.delete(question.getUid());
    verify(questionRepository, times(1)).save(question);
  }

  @Test
  void fetchAll() {
    when(questionRepository.findAll()).thenReturn(createQuestionsList());
    final var result = questionService.fetchAll();
    assertEquals(2, result.size());
    assertEquals("Java", result.get(0).getQuestion());
  }

  QuestionFilterRequest filterRequest =
      new QuestionFilterRequest("question", false, "easy", "topic-uuid", "domain-uuid", 0, 5);

  @Test
  void fetchByFilter() {
    Pageable pageable = PageRequest.of(filterRequest.page(), filterRequest.size());
    Page<Question> expectedPage =
        new PageImpl<>(createQuestionsList(), pageable, createQuestionsList().size());
    when(questionRepository.findAll(any(Specification.class), any(Pageable.class)))
        .thenReturn(expectedPage);
    Page<Question> actualPage = questionService.fetchByFilter(filterRequest);
    assertEquals(2, actualPage.stream().count());
  }
}
