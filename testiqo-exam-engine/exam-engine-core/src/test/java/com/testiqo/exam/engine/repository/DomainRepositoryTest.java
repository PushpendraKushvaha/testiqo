package com.testiqo.exam.engine.repository;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainData;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domainList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.testiqo.exam.engine.utils.TestConstant;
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
class DomainRepositoryTest {
  @Autowired DomainRepository domainRepository;

  @Test
  void save() {
    final var result = domainRepository.save(createDomainData());
    assertEquals("Java", result.getName());
  }

  @Test
  @Order(1)
  void findAll() {
    domainRepository.saveAll(domainList);
    final var result = domainRepository.findAll();
    assertEquals(2, result.size());
    assertEquals("MySQL", result.get(1).getName());
  }

  @Test
  void findAllWhenEmptyDatabase() {
    domainRepository.deleteAll();
    final var result = domainRepository.findAll();
    assertTrue(result.isEmpty());
  }

  @Test
  void testDeleteByUid() {
    domainRepository.save(createDomainData());
    domainRepository.deleteByUid("13a548f9-6310-46e9-8e9a-d57302b95485");
    assertFalse(domainRepository.findById(1).isPresent());
  }

  @Test
  void findByUid() {
    domainRepository.save(createDomainData());
    final var result = domainRepository.findByUid("13a548f9-6310-46e9-8e9a-d57302b95485");
    assertEquals("Java", result.getName());
  }

  @Test
  void findByUidNonExistentUid() {
    domainRepository.save(createDomainData());
    final var result = domainRepository.findByUid("6894c5d5-9c32-45eb-9664-d4bd7f085fa7");
    assertNull(result);
  }
}
