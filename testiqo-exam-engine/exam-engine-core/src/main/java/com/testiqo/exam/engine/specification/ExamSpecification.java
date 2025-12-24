package com.testiqo.exam.engine.specification;

import com.testiqo.exam.engine.dto.request.ExamFilterRequest;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Exam;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.utils.Constant;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class ExamSpecification implements Specification<Exam> {

  private final ExamFilterRequest questionFilterRequest;

  public ExamSpecification(final ExamFilterRequest questionFilterRequest) {
    this.questionFilterRequest = questionFilterRequest;
  }

  @Override
  public Predicate toPredicate(
      Root<Exam> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
    Join<Question, Domain> domainJoin = root.join(Constant.DOMAIN_COLUMN);
    Predicate examArchivePredicate = getArchivePredicate(root, criteriaBuilder);

    if (StringUtils.hasLength(questionFilterRequest.search())
        || StringUtils.hasLength(questionFilterRequest.domain())) {
      Predicate predicateForSearch =
          criteriaBuilder.or(
              criteriaBuilder.like(
                  root.get(Constant.EXAM_CODE),
                  Constant.PERCENTAGE + questionFilterRequest.search() + Constant.PERCENTAGE),
              criteriaBuilder.like(
                  root.get(Constant.NAME),
                  Constant.PERCENTAGE + questionFilterRequest.search() + Constant.PERCENTAGE),
              criteriaBuilder.and(
                  criteriaBuilder.equal(
                      domainJoin.get(Constant.UUID), questionFilterRequest.domain())));
      return criteriaBuilder.and(examArchivePredicate, predicateForSearch);
    }
    return criteriaBuilder.and(examArchivePredicate);
  }

  private Predicate getArchivePredicate(Root<Exam> root, CriteriaBuilder criteriaBuilder) {
    Predicate examArchivePredicate = criteriaBuilder.isFalse(root.get(Constant.ARCHIVE));
    if (questionFilterRequest.archive()) {
      examArchivePredicate = criteriaBuilder.isTrue(root.get(Constant.ARCHIVE));
    }
    return examArchivePredicate;
  }
}
