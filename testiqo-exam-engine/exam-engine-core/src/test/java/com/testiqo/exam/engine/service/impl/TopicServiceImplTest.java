package com.testiqo.exam.engine.service.impl;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomain;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.questionList;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.createTopic;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.repository.TopicRepository;
import com.testiqo.exam.engine.service.DomainService;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;

@ExtendWith(MockitoExtension.class)
@AutoConfigureTestDatabase(replace = Replace.NONE)
class TopicServiceImplTest {

  @InjectMocks TopicServiceImpl topicService;
  @Mock TopicRepository topicRepository;
  @Mock DomainService domainService;
  private Topic topic;

  @BeforeEach
  void addTestRecord() {
    domain = createDomain();
    topic = createTopic(domain);
  }

  @Test
  void saveTopic() {
    when(domainService.findByUid("13a548f9-6310-46e9-8e9a-d57302b95485")).thenReturn(domain);
    when(topicRepository.save(topic)).thenReturn(topic);
    final var result = topicService.save(topic);
    assertEquals("Java", result.getName());
  }

  @Test
  void getAllTopics() {
    List<Topic> topicList =
        Arrays.asList(
            new Topic(1, domain, questionList, "1234z637-c6c1-4dc3-9755-9f6ad974d70b", "java"),
            (new Topic(2, domain, questionList, "828dc55b-0089-4213-91e8-0406a00a53c3", "MYSql")));
    when(topicRepository.findAll()).thenReturn(topicList);
    final var result = topicService.getAll();
    assertEquals(2, result.size());
    assertEquals("java", result.get(0).getName());
  }

  @Test
  void deleteTopicByUid() {
    when(topicRepository.getTopicByUid(topic.getUid())).thenReturn(topic);
    topicService.delete(topic.getUid());
    verify(topicRepository, times(1)).delete(topic);
  }

  @Test
  void getTopicByDomainUid() {
    when(topicRepository.getTopicByUid(topic.getUid())).thenReturn(topic);
    final var result = topicService.findByUid(topic.getUid());
    assertEquals("Java", result.getName());
  }
}
