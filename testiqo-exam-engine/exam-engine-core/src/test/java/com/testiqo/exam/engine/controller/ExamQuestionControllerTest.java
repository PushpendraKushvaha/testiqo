package com.testiqo.exam.engine.controller;

import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.createBaseResponseForGetByUid;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.createBaseResponseForGetQuestionByExamCode;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.createBaseResponseForSave;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.createBaseResponseForUpdate;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.examQuestionRequest;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.examQuestionUpdateRequest;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.getByUidResponse;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.getQuestionByExamCodeResponse;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.saveResponse;
import static com.testiqo.exam.engine.utils.examQuestion.ExamQuestionTestData.updateResponse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.testiqo.exam.engine.TestConfiguration.JsonTestConfig;
import com.testiqo.exam.engine.dto.request.ExamQuestionRequest;
import com.testiqo.exam.engine.handler.ExamQuestionHandler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

@ExtendWith(SpringExtension.class)
@WebMvcTest(ExamQuestionController.class)
@Import(JsonTestConfig.class)
class ExamQuestionControllerTest {
  @Autowired private MockMvc mockMvc;
  @MockBean ExamQuestionHandler examQuestionHandler;

  @Test
  void save() throws Exception {
    when(examQuestionHandler.save(any(ExamQuestionRequest.class)))
        .thenReturn(createBaseResponseForSave());
    final var requestBuilder =
        post("/api/exam-question")
            .contentType(MediaType.APPLICATION_JSON)
            .content(examQuestionRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(saveResponse()))
        .andReturn();
  }

  @Test
  void update() throws Exception {
    when(examQuestionHandler.update(any(ExamQuestionRequest.class)))
        .thenReturn(createBaseResponseForUpdate());
    final var requestBuilder =
        put("/api/exam-question")
            .contentType(MediaType.APPLICATION_JSON)
            .content(examQuestionUpdateRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(updateResponse()))
        .andReturn();
  }

  @Test
  void getByUid() throws Exception {
    when(examQuestionHandler.getQuestionByUid(anyString()))
        .thenReturn(createBaseResponseForGetByUid());

    final var requestBuilder =
        get("/api/exam-question/6a6d6d97-4a0e-4ff8-9e86-4c4ccf353307")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(getByUidResponse()))
        .andReturn();
  }

  @Test
  void getQuestionByExamCode() throws Exception {
    when(examQuestionHandler.getQuestionByExamCode(anyString(), anyString()))
        .thenReturn(createBaseResponseForGetQuestionByExamCode());

    final var requestBuilder =
        get("/api/exam-question/exam/TQJAMPF23051816/4ea41919-90a2-4079-9ebc-ca33dabd2ee3")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(getQuestionByExamCodeResponse()))
        .andReturn();
  }
}
