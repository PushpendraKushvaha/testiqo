package com.testiqo.exam.engine.service;

import com.testiqo.exam.engine.entity.Topic;
import java.util.List;

public interface TopicService {

  Topic save(Topic topic);

  List<Topic> getAll();

  void delete(String uid);

  List<Topic> getByDomainUid(String domainUid);

  Topic findByUid(String uid);
}
