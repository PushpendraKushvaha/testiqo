package com.testiqo.exam.engine;

import com.testiqo.exam.engine.utils.TestConstant;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles(TestConstant.TEST_PROFILE)
@EnableJpaRepositories(basePackages = "com.testiqo.exam.engine.repository")
@EntityScan("com.testiqo.exam.engine.entity")
public class ExamEngineApplicationTest {
  @Test
  void contextLoads() {}
}
