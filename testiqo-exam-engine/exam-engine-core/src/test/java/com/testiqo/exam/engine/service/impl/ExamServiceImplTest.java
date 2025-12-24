package com.testiqo.exam.engine.service.impl;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;
import static com.testiqo.exam.engine.utils.exam.ExamTestData.createExamFilterRequest;
import static com.testiqo.exam.engine.utils.exam.ExamTestData.exam;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.repository.ExamRepository;
import com.testiqo.exam.engine.service.DomainService;
import com.testiqo.exam.engine.specification.ExamSpecification;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class ExamServiceImplTest {
  @InjectMocks ExamServiceImpl examService;
  @Mock ExamRepository examRepository;
  @Mock DomainService domainService;

  @Test
  void save() {
    when(domainService.findByUid(exam.getDomain().getUid())).thenReturn(domain);
    when(examRepository.save(exam)).thenReturn(exam);
    final var result = examService.save(exam);
    assertEquals(result.getId(), exam.getId());
  }

  @Test
  void update() {
    when(examRepository.findByUid(exam.getUid())).thenReturn(exam);
    when(domainService.findByUid(exam.getDomain().getUid())).thenReturn(domain);
    when(examRepository.save(exam)).thenReturn(exam);
    final var result = examService.update(exam);
    assertEquals(result.getId(), exam.getId());
  }

  @Test
  void delete() {
    when(examRepository.findByUid(exam.getUid())).thenReturn(exam);
    when(domainService.findByUid(exam.getDomain().getUid())).thenReturn(domain);
    when(examRepository.save(exam)).thenReturn(exam);
    examService.delete(exam.getUid());
    assertTrue(exam.isDeleted());
    verify(examRepository).save(exam);
  }

  @Test
  void getByFilter() {
    Pageable pageable =
        PageRequest.of(createExamFilterRequest().page(), createExamFilterRequest().size());
    Page<Exam> mockPage = mock(Page.class);

    when(examRepository.findAll(any(ExamSpecification.class), eq(pageable))).thenReturn(mockPage);

    final var result = examService.getByFilter(createExamFilterRequest());
    assertNotNull(result);
    assertEquals(mockPage, result);
    verify(examRepository).findAll(any(ExamSpecification.class), eq(pageable));
  }
}
