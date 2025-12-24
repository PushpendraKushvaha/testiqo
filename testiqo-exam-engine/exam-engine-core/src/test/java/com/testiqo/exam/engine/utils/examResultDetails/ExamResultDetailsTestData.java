package com.testiqo.exam.engine.utils.examResultDetails;

import static com.testiqo.exam.engine.utils.domain.DomainTestData.domain;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.createQuestion;
import static com.testiqo.exam.engine.utils.questionMcq.QuestionMcqTestData.questionMcq;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.topic;

import com.testiqo.exam.engine.entity.ExamQuestionAnswers;
import java.util.ArrayList;
import java.util.List;

public class ExamResultDetailsTestData {
  public static final List<ExamQuestionAnswers> EXAM_QUESTION_ANSWERS_LIST = createExamResultDetailsList();

  public static List<ExamQuestionAnswers> createExamResultDetailsList() {
    List<ExamQuestionAnswers> examQuestionAnswersList = new ArrayList<>();
    examQuestionAnswersList.add(
        new ExamQuestionAnswers(
            1,
            "80f66eaa-2fc7-4170-8470-feb83ddbf6b0",
            createQuestion(domain, topic, questionMcq),
            1,
            "abc",
            false));
    return examQuestionAnswersList;
  }
}
