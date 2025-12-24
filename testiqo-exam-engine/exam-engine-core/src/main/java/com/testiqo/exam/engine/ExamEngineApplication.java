package com.testiqo.exam.engine;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableDiscoveryClient
@EnableAspectJAutoProxy
public class ExamEngineApplication {

  private static final Logger log = LoggerFactory.getLogger(ExamEngineApplication.class);

  public static void main(String[] args) {
    log.info("Starting Exam Engine Application");
    SpringApplication.run(ExamEngineApplication.class);
  }
}
