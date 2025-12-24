package com.testiqo.exam.engine.service.impl;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domainList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.testiqo.exam.engine.repository.DomainRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DomainServiceImplTest {
  @InjectMocks DomainServiceImpl domainService;
  @Mock DomainRepository domainRepository;

  final String domainUid = "13a548f9-6310-46e9-8e9a-d57302b95485";

  @Test
  void testSaveDomain() {
    when(domainRepository.save(domain)).thenReturn(domain);
    final var result = domainService.save(domain);
    assertEquals(result.getId(), 1);
  }

  @Test
  void testFindAllDomains() {
    when(domainRepository.findAll()).thenReturn(domainList);
    final var result = domainService.findAll();
    assertEquals(2, result.size());
    assertEquals("MySQL", result.get(1).getName());
  }

  @Test
  void testDeleteDomain() {
    domainService.delete(domainUid);
    verify(domainRepository, times(1)).deleteByUid(domainUid);
  }

  @Test
  void findByUid() {
    when(domainRepository.findByUid(domainUid)).thenReturn(domain);
    final var result = domainService.findByUid(domainUid);
    assertEquals("Java", result.getName());
  }
}
