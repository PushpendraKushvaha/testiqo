package com.testiqo.exam.engine.repository;

import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.projection.DomainTopicWiseQuestionSummary;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepository
    extends JpaRepository<Question, Integer>, JpaSpecificationExecutor<Question> {
  Question findByUid(String uid);

  List<Question> findAllByUidIn(List<String> questionUidList);

  @Query(
      value =
          """
                     SELECT
                        d.name AS DOMAIN,
                        t.name AS topic,
                        COUNT(q.id) AS total
                      FROM
                        question q
                      JOIN DOMAIN d ON
                        q.domain_id = d.id
                      JOIN topic t ON
                        q.topic_id = t.id
                      WHERE
                        q.is_deleted = FALSE
                      GROUP BY
                        d.id,
                        t.id
                      ORDER BY
                        d.name;
                """,
      nativeQuery = true)
  List<DomainTopicWiseQuestionSummary> getQuestionSummary();
}
