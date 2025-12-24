package com.testiqo.exam.engine.repository;

import com.testiqo.exam.engine.entity.Topic;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicRepository extends JpaRepository<Topic, Integer> {

  @Query("select t from Topic t where t.domain.uid = :domainUid")
  List<Topic> findAllTopicByDomainId(@Param("domainUid") String domainUid);

  void deleteByUid(String uid);

  Topic getTopicByUid(String uid);
}
