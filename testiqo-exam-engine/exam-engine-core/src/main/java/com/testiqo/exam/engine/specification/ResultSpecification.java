package com.testiqo.exam.engine.specification;

import com.testiqo.exam.engine.dto.request.ResultFilterRequest;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.ExamResult;
import com.testiqo.exam.engine.utils.Constant;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ResultSpecification implements Specification<ExamResult> {

  private final ResultFilterRequest resultFilterRequest;

  public ResultSpecification(final ResultFilterRequest resultFilterRequest) {
    this.resultFilterRequest = resultFilterRequest;
  }

  @Override
  public Predicate toPredicate(
      Root<ExamResult> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
    Join<ExamResult, Exam> examResultExamJoin = root.join(Constant.EXAM_COLUMN);
    Join<Exam, Domain> domainJoin = examResultExamJoin.join(Constant.DOMAIN_COLUMN);

    Predicate predicateForDomain;
    Predicate predicateForExamCode;
    Predicate predicateForCandidate;
    Predicate predicateForExamDate;

    List<Predicate> predicateList = new ArrayList<>();
    if (StringUtils.hasLength(resultFilterRequest.examCode())) {
      predicateForExamCode =
          criteriaBuilder.like(
              criteriaBuilder.upper(examResultExamJoin.get(Constant.EXAM_CODE)),
              Constant.PERCENTAGE
                  + resultFilterRequest.examCode().toUpperCase()
                  + Constant.PERCENTAGE);
      predicateList.add(predicateForExamCode);
    }
    if (StringUtils.hasLength(resultFilterRequest.candidateName())) {
      predicateForCandidate =
          criteriaBuilder.like(
              criteriaBuilder.upper(root.get(Constant.CANDIDATE_COLUMN)),
              Constant.PERCENTAGE
                  + resultFilterRequest.candidateName().toUpperCase()
                  + Constant.PERCENTAGE);
      predicateList.add(predicateForCandidate);
    }
    if (StringUtils.hasLength(resultFilterRequest.domain())) {
      predicateForDomain =
          criteriaBuilder.equal(domainJoin.get(Constant.UUID), resultFilterRequest.domain());
      predicateList.add(predicateForDomain);
    }

    predicateForExamDate =
        (resultFilterRequest.startDate() != null)
            ? (resultFilterRequest.endDate() != null)
                ? criteriaBuilder.between(
                    root.get(Constant.DATE_OF_EXAM),
                    resultFilterRequest.startDate(),
                    resultFilterRequest.endDate())
                : criteriaBuilder.between(
                    root.get(Constant.DATE_OF_EXAM),
                    resultFilterRequest.startDate(),
                    LocalDateTime.now())
            : null;

    if (predicateForExamDate != null) {
      predicateList.add(predicateForExamDate);
    }
    criteriaBuilder.desc(root.get(Constant.DATE_OF_EXAM));
    return criteriaBuilder.and(predicateList.toArray(new Predicate[predicateList.size()]));
  }
}
