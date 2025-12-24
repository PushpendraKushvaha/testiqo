package com.testiqo.exam.engine.repository;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainData;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.createTopic;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.topicList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.utils.TestConstant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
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
@TestMethodOrder(OrderAnnotation.class)
class TopicRepositoryTest {

  @Autowired TopicRepository topicRepository;
  @Autowired DomainRepository domainRepository;

  private final Domain domain = createDomainData();
  private final Topic topic = createTopic(domain);

  @BeforeEach
  void setUp() {
    domainRepository.save(domain);
    topicRepository.save(topic);
  }

  @Test
  void findAllTopicByDomainId() {
    final var result =
        topicRepository.findAllTopicByDomainId("13a548f9-6310-46e9-8e9a-d57302b95vdc");
    assertTrue(result.isEmpty());
  }

  @Test
  void findAllTopicByDomainIdNonExistentUid() {
    final var result =
        topicRepository.findAllTopicByDomainId("13a548f9-6310-46e9-8e9a-d57302b95485");
    assertEquals(1, result.size());
    assertEquals("Java", result.get(0).getName());
  }

  @Test
  void getTopicByUid() {
    final var result = topicRepository.getTopicByUid(topic.getUid());
    assertEquals("Java", result.getName());
  }

  @Test
  void getTopicByUidNonExistentUid() {
    final var result = topicRepository.getTopicByUid("6894c5d5-9c32-45eb-9664-d4bd7f085fa7");
    assertNull(result);
  }

  @Test
  @Order(1)
  void deleteByUid() {
    topicRepository.deleteByUid(topic.getUid());
    assertFalse(topicRepository.findById(1).isPresent());
  }

  @Test
  void save() {
    final var result = topicRepository.save(topic);
    assertEquals("Java", result.getName());
  }

  @Test
  void findAll() {
    topicRepository.saveAll(topicList);
    final var result = topicRepository.findAll();
    assertEquals("Java", result.get(0).getName());
  }

  @Test
  void findAllWhenEmptyDatabase() {
    topicRepository.deleteAll();
    final var result = topicRepository.findAll();
    assertTrue(result.isEmpty());
  }
}
