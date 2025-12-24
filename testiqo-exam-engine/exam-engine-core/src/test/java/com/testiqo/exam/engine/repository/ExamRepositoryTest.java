package com.testiqo.exam.engine.repository;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.createDomainData;
import static com.testiqo.exam.engine.utils.exam.ExamTestData.createExamData;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.utils.TestConstant;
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
class ExamRepositoryTest {
  @Autowired ExamRepository examRepository;
  @Autowired DomainRepository domainRepository;

  public static final Domain domain = createDomainData();
  public static final Exam exam = createExamData(domain);

  @Test
  void findByUid() {
    final var savedDomain = domainRepository.save(domain);
    exam.setDomain(savedDomain);
    examRepository.save(exam);
    final var result = examRepository.findByUid(exam.getUid());
    assertEquals("MySQL", result.getName());
  }

  @Test
  void findByExamCode() {
    final var savedDomain = domainRepository.save(domain);
    exam.setDomain(savedDomain);
    examRepository.save(exam);
    final var result = examRepository.findByExamCode(exam.getExamCode());
    assertEquals("EXAM123", result.getExamCode());
  }

  @Test
  void save() {
    final var savedDomain = domainRepository.save(domain);
    exam.setDomain(savedDomain);
    final var result = examRepository.save(exam);
    assertEquals(exam.getName(), result.getName());
  }
}
