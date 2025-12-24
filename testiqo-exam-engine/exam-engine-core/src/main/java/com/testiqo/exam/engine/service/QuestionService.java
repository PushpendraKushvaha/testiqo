package com.testiqo.exam.engine.service;

import com.testiqo.exam.engine.dto.request.QuestionFilterRequest;
import com.testiqo.exam.engine.dto.response.QuestionSummaryResponse;
import com.testiqo.exam.engine.entity.Question;
import java.util.List;
import org.springframework.data.domain.Page;

public interface QuestionService {

  Question save(Question question);

  Question update(Question question);

  Question findByUid(String uid);

  void delete(String uid);

  List<Question> fetchAll();

  Page<Question> fetchByFilter(QuestionFilterRequest questionFilterRequest);

  List<Question> findAllByUidIn(List<String> questionUidList);

  QuestionSummaryResponse getDomainAndTopicWiseQuestionSummary();
}
