package com.testiqo.exam.engine.service.impl;

import com.testiqo.exam.engine.dto.request.QuestionFilterRequest;
import com.testiqo.exam.engine.dto.response.DomainAndTopicWiseQuestionSummary;
import com.testiqo.exam.engine.dto.response.QuestionSummaryResponse;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.entity.Question;
import com.testiqo.exam.engine.entity.QuestionMcq;
import com.testiqo.exam.engine.entity.Topic;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.mapper.QuestionsMapper;
import com.testiqo.exam.engine.projection.DomainTopicWiseQuestionSummary;
import com.testiqo.exam.engine.repository.QuestionRepository;
import com.testiqo.exam.engine.service.DomainService;
import com.testiqo.exam.engine.service.QuestionService;
import com.testiqo.exam.engine.service.TopicService;
import com.testiqo.exam.engine.utils.Constant;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Transactional
@Service
public class QuestionServiceImpl implements QuestionService {
  private final Logger log = LoggerFactory.getLogger(QuestionServiceImpl.class);

  private final QuestionRepository questionRepository;

  private final DomainService domainService;

  private final TopicService topicService;

  private final MessageSource messageSource;

  private final QuestionsMapper questionsMapper;

  QuestionServiceImpl(
      final QuestionRepository questionRepository,
      final DomainService domainService,
      final TopicService topicService,
      final MessageSource messageSource,
      final QuestionsMapper questionsMapper) {
    this.questionRepository = questionRepository;
    this.topicService = topicService;
    this.domainService = domainService;
    this.messageSource = messageSource;
    this.questionsMapper = questionsMapper;
  }

  @Override
  public Question save(Question question) {
    Topic topic = topicService.findByUid(question.getTopic().getUid());

    validateTopic(question, topic.getDomain().getUid());
    question.setDomain(domainService.findByUid(question.getDomain().getUid()));
    question.setTopic(topic);
    List<QuestionMcq> questionMcqList = question.getQuestionMcq();
    questionMcqList.forEach(questionMcq -> questionMcq.setUid(UUID.randomUUID().toString()));
    question.setQuestionMcq(questionMcqList);
    return questionRepository.save(question);
  }

  @Override
  public Question update(Question question) {

    Question dbQuestion = findByUid(question.getUid());
    Topic topic = dbQuestion.getTopic();
    validateTopic(dbQuestion, topic.getDomain().getUid());
    List<QuestionMcq> questionMcqList = question.getQuestionMcq();
    questionMcqList.forEach(mcq -> mcq.setUid(UUID.randomUUID().toString()));
    question.setId(dbQuestion.getId());
    question.setCreatedDate(dbQuestion.getCreatedDate());
    question.setDomain(dbQuestion.getDomain());
    question.setTopic(topic);
    question.setQuestionMcq(questionMcqList);
    return questionRepository.save(question);
  }

  private void validateTopic(Question request, String domainUid) {
    if (!request.getDomain().getUid().equals(domainUid)) {
      throw new TestiqoException(
          ResultCode.DOMAIN_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "question.domain.not.found", new String[] {}, Locale.getDefault()));
    }
  }

  @Override
  public Question findByUid(String uid) {
    Question question = questionRepository.findByUid(uid);
    if (Objects.isNull(question)) {
      throw new TestiqoException(
          ResultCode.QUESTION_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.no.data.found.for.uid",
              new String[] {Constant.QUESTION, uid},
              Locale.getDefault()));
    }
    return question;
  }

  @Override
  public void delete(String uid) {
    Question question = findByUid(uid);
    log.debug("Fetched question - UID: '{}', Question: {}", uid, question);
    question.setDeleted(true);
    questionRepository.save(question);
  }

  @Override
  public List<Question> fetchAll() {
    return questionRepository.findAll();
  }

  @Override
  public Page<Question> fetchByFilter(QuestionFilterRequest questionFilterRequest) {
    Pageable paging = PageRequest.of(questionFilterRequest.page(), getSize(questionFilterRequest));
    Specification<Question> questionsSpecification =
        getQuestionSpecification(questionFilterRequest);
    return questionRepository.findAll(questionsSpecification, paging);
  }

  @Override
  public List<Question> findAllByUidIn(List<String> questionUidList) {
    return questionRepository.findAllByUidIn(questionUidList);
  }

  private static int getSize(QuestionFilterRequest questionFilterRequest) {
    return questionFilterRequest.size() <= 0 ? 5 : questionFilterRequest.size();
  }

  private Specification<Question> getQuestionSpecification(
      QuestionFilterRequest questionFilterRequest) {
    return (root, query, cb) -> {
      Join<Question, Domain> domainJoin = root.join(Constant.DOMAIN_COLUMN);
      Predicate domainPredicate =
          cb.equal(domainJoin.get(Constant.UUID), questionFilterRequest.domain());

      Predicate optionalPredicate = getPredicate(questionFilterRequest, root, cb);

      return cb.and(domainPredicate, optionalPredicate);
    };
  }

  private Predicate getPredicate(
      QuestionFilterRequest questionFilterRequest, Root<Question> root, CriteriaBuilder cb) {
    Predicate optionalPredicate = cb.conjunction();
    if (StringUtils.hasLength(questionFilterRequest.topic())) {
      Join<Question, Topic> topicJoin = root.join(Constant.TOPIC_COLUMN);
      optionalPredicate =
          cb.and(
              optionalPredicate,
              cb.equal(topicJoin.get(Constant.UUID), questionFilterRequest.topic()));
    }
    if (StringUtils.hasLength(questionFilterRequest.search())) {
      optionalPredicate =
          cb.and(
              optionalPredicate,
              cb.like(
                  root.get(Constant.QUESTION_COLUMN),
                  Constant.PERCENTAGE + questionFilterRequest.search() + Constant.PERCENTAGE));
    }
    if (StringUtils.hasLength(questionFilterRequest.complexity())) {
      optionalPredicate =
          cb.and(
              optionalPredicate,
              cb.equal(root.get(Constant.COMPLEXITY), questionFilterRequest.complexity()));
    }
    optionalPredicate =
        questionFilterRequest.archive()
            ? cb.and(optionalPredicate, cb.equal(root.get(Constant.ARCHIVE), true))
            : cb.and(optionalPredicate, cb.equal(root.get(Constant.ARCHIVE), false));
    return optionalPredicate;
  }

  @Override
  public QuestionSummaryResponse getDomainAndTopicWiseQuestionSummary() {
    List<DomainTopicWiseQuestionSummary> dbSummaryList = questionRepository.getQuestionSummary();

    List<DomainAndTopicWiseQuestionSummary> response = new ArrayList<>();

    Map<String, List<DomainTopicWiseQuestionSummary>> domainWiseGrouping =
        dbSummaryList.stream()
            .collect(Collectors.groupingBy(DomainTopicWiseQuestionSummary::getDomain));

    long totalQuestions = 0;

    for (Map.Entry<String, List<DomainTopicWiseQuestionSummary>> questionSummary :
        domainWiseGrouping.entrySet()) {
      int totalDomainQuestions = 0;
      List<DomainTopicWiseQuestionSummary> topicWiseQuestionSummaries = questionSummary.getValue();
      totalDomainQuestions =
          topicWiseQuestionSummaries.stream()
              .mapToInt(DomainTopicWiseQuestionSummary::getTotal)
              .sum();
      totalQuestions += totalDomainQuestions;
      response.add(
          new DomainAndTopicWiseQuestionSummary(
              questionSummary.getKey(),
              totalQuestions,
              questionsMapper.toTopicWiseQuestionSummary(topicWiseQuestionSummaries)));
    }

    return new QuestionSummaryResponse(totalQuestions, response);
  }
}
