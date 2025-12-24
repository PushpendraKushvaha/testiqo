package com.testiqo.exam.engine.service.impl;

import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.repository.TopicRepository;
import com.testiqo.exam.engine.service.DomainService;
import com.testiqo.exam.engine.service.TopicService;
import com.testiqo.exam.engine.utils.Constant;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class TopicServiceImpl implements TopicService {
  private final Logger log = LoggerFactory.getLogger(TopicServiceImpl.class);

  private final TopicRepository topicRepository;
  private final DomainService domainService;

  private final MessageSource messageSource;

  TopicServiceImpl(
      final TopicRepository topicRepository,
      final DomainService domainService,
      final MessageSource messageSource) {
    this.topicRepository = topicRepository;
    this.domainService = domainService;
    this.messageSource = messageSource;
  }

  @Override
  public Topic save(Topic topic) {
    Domain domain = domainService.findByUid(topic.getDomain().getUid());
    topic.setDomain(domain);
    return topicRepository.save(topic);
  }

  @Override
  public List<Topic> getAll() {
    return topicRepository.findAll();
  }

  @Override
  public void delete(String uid) {
    Topic topic = findByUid(uid);
    topicRepository.delete(topic);
  }

  @Override
  public List<Topic> getByDomainUid(String domainUid) {
    return topicRepository.findAllTopicByDomainId(domainUid);
  }

  @Override
  public Topic findByUid(String uid) {
    Topic topic = topicRepository.getTopicByUid(uid);
    log.debug("Topic fetched for UID: '{}', Topic: {}", uid, topic);
    if (Objects.isNull(topic)) {
      throw new TestiqoException(
          ResultCode.TOPIC_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.no.data.found.for.uid",
              new String[] {Constant.TOPIC, uid},
              Locale.getDefault()));
    }
    return topic;
  }
}
