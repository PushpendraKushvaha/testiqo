package com.testiqo.exam.engine.controller;

import static com.testiqo.exam.engine.utils.exam.ExamTestData.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.testiqo.exam.engine.TestConfiguration.JsonTestConfig;
import com.testiqo.exam.engine.dto.request.ExamFilterRequest;
import com.testiqo.exam.engine.dto.request.ExamRequest;
import com.testiqo.exam.engine.dto.request.UpdateExamRequest;
import com.testiqo.exam.engine.handler.ExamHandler;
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
@WebMvcTest(ExamController.class)
@Import(JsonTestConfig.class)
class ExamControllerTest {
  @Autowired private MockMvc mockMvc;
  @MockBean ExamHandler examHandler;

  @Test
  void save() throws Exception {
    when(examHandler.save(any(ExamRequest.class))).thenReturn(createBaseResponseForSave());
    final var requestBuilder =
        post("/api/exam").contentType(MediaType.APPLICATION_JSON).content(saveRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(saveResponse()))
        .andReturn();
  }

  @Test
  void update() throws Exception {
    when(examHandler.update(any(UpdateExamRequest.class)))
        .thenReturn(createBaseResponseForUpdate());
    final var requestBuilder =
        put("/api/exam").contentType(MediaType.APPLICATION_JSON).content(updateRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(updateResponse()))
        .andReturn();
  }

  @Test
  void delete() throws Exception {
    final String uid = "b517c958-1af4-4373-b723-c5ed81235a71";
    when(examHandler.delete(anyString())).thenReturn(createBaseResponseForDelete());
    final var requestBuilder =
        patch("/api/exam/{uid}", uid).contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(deleteResponse()))
        .andReturn();
  }

  @Test
  void getByUid() throws Exception {
    final String uid = "b517c958-1af4-4373-b723-c5ed81235a71";
    when(examHandler.getByUid(anyString())).thenReturn(createBaseResponseForGetByUid());
    final var requestBuilder = get("/api/exam/{uid}", uid).contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(getByUidResponse()))
        .andReturn();
  }

  @Test
  void getByFilter() throws Exception {
    when(examHandler.getByFilter(any(ExamFilterRequest.class)))
        .thenReturn(createBaseResponseForGetByFilter());
    final var requestBuilder =
        post("/api/exam/filter")
            .contentType(MediaType.APPLICATION_JSON)
            .content(getByFilterRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(getByFilterResponse()))
        .andReturn();
  }
}
