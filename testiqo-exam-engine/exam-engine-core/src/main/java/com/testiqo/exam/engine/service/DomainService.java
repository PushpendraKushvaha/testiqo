package com.testiqo.exam.engine.service;

import com.testiqo.exam.engine.entity.Domain;
import java.util.List;

public interface DomainService {

  Domain save(Domain domain);

  List<Domain> findAll();

  void delete(String uid);

  Domain findByUid(String uid);
}
