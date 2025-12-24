package com.testiqo.exam.engine.repository;

import com.testiqo.exam.engine.entity.ExamResult;
import com.testiqo.exam.engine.projection.DomainWiseExamDetailsProjection;
import com.testiqo.exam.engine.projection.DomainWiseExamSummary;
import com.testiqo.exam.engine.projection.DomainWiseSuccessRatio;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamResultRepository
    extends JpaRepository<ExamResult, Integer>, JpaSpecificationExecutor<ExamResult> {

  ExamResult findExamResultByUid(String uid);

  ExamResult findByUid(String uid);

  @Modifying
  @Query("update ExamResult set agree =:agree,startTime =:startTime where uid = :uid")
  Integer updateByUid(
      @Param("uid") String uid,
      @Param("startTime") LocalDateTime startTime,
      @Param("agree") boolean agree);

  @Query(
      value =
          """
                    SELECT
                      d.name as domain,
                      count(d.id) as exams
                    FROM
                      exam_result er
                    JOIN exam e on
                      er.exam_id = e.id
                    JOIN "domain" d on
                      e.domain_id = d.id
                    WHERE
                      er.start_time >= date_trunc('month',
                      current_timestamp)
                    GROUP BY
                      d.id
                 """,
      nativeQuery = true)
  List<DomainWiseExamSummary> getDomainWiseTotalExams();

  @Query(
      value =
          """
                 SELECT
                  domain.name AS domain,
                  COUNT(exam_result.id) AS totalExams
                 FROM
                  exam_result
                 JOIN exam ON
                  exam_result.exam_id = exam.id
                 JOIN domain ON
                  exam.domain_id = domain.id
                 GROUP BY
                  domain.name;
              """,
      nativeQuery = true)
  List<DomainWiseExamDetailsProjection> countExamsAndExamResultsPerDomain();

  @Query(
      value =
          """
                  SELECT
                    d."name" AS domain,
                    COUNT(*) AS totalCount,
                    SUM(CASE WHEN er.is_pass THEN 1 ELSE 0 END) AS totalPass,
                    SUM(CASE WHEN NOT er.is_pass THEN 1 ELSE 0 END) AS totalFail,
                    (SUM(CASE WHEN er.is_pass THEN 1 ELSE 0 END) * 100.0) / COUNT(*) AS passPercentage,
                    (SUM(CASE WHEN NOT er.is_pass THEN 1 ELSE 0 END) * 100.0) / COUNT(*) AS failPercentage
                  FROM
                    exam_result er
                  JOIN public.exam e ON
                    er.exam_id = e.id
                  JOIN domain d ON
                    e.domain_id = d.id
                  GROUP BY
                    d.name;
                 """,
      nativeQuery = true)
  List<DomainWiseSuccessRatio> getDomainWiseSuccessRatio();
}
