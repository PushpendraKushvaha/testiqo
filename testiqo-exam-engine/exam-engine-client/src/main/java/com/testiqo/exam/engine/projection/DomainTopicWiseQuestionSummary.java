package com.testiqo.exam.engine.projection;

public interface DomainTopicWiseQuestionSummary {
  String getDomain();

  String getTopic();

  Integer getTotal();
}
