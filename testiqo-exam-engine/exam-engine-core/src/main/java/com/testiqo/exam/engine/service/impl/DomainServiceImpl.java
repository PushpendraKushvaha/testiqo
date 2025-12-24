package com.testiqo.exam.engine.service.impl;

import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.repository.DomainRepository;
import com.testiqo.exam.engine.service.DomainService;
import com.testiqo.exam.engine.utils.Constant;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class DomainServiceImpl implements DomainService {
  private final Logger log = LoggerFactory.getLogger(DomainServiceImpl.class);

  private final DomainRepository domainRepository;
  private final MessageSource messageSource;

  DomainServiceImpl(final DomainRepository domainRepository, final MessageSource messageSource) {
    this.messageSource = messageSource;
    this.domainRepository = domainRepository;
  }

  @Override
  public Domain save(Domain domain) {
    return domainRepository.save(domain);
  }

  @Override
  public List<Domain> findAll() {
    return domainRepository.findAll();
  }

  @Override
  public void delete(String uid) {
    domainRepository.deleteByUid(uid);
  }

  @Override
  public Domain findByUid(String uid) {
    Domain domain = domainRepository.findByUid(uid);
    log.debug("Domain with UID '{}' found: {}", uid, domain);
    if (Objects.isNull(domain)) {
      throw new TestiqoException(
          ResultCode.DOMAIN_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.no.data.found.for.uid",
              new String[] {Constant.DOMAIN, uid},
              Locale.getDefault()));
    }
    return domain;
  }
}
