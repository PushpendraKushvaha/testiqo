package com.testiqo.exam.engine.projection;

public interface DomainWiseSuccessRatio {

  String getDomain();

  int getTotalCount();

  int getTotalPass();

  int getTotalFail();

  double getPassPercentage();

  double getFailPercentage();
}
