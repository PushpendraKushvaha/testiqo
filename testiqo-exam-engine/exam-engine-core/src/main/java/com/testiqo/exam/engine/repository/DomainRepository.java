package com.testiqo.exam.engine.repository;

import com.testiqo.exam.engine.entity.Domain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DomainRepository extends JpaRepository<Domain, Integer> {

  void deleteByUid(String uid);

  Domain findByUid(String uid);
}
