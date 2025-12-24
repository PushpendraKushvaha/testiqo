package com.testiqo.exam.engine.controller;

import static com.testiqo.exam.engine.utils.BaseResponseUtil.createBaseResponseForDelete;
import static com.testiqo.exam.engine.utils.question.QuestionTestData.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.testiqo.exam.engine.TestConfiguration.JsonTestConfig;
import com.testiqo.exam.engine.dto.request.QuestionFilterRequest;
import com.testiqo.exam.engine.dto.request.QuestionRequest;
import com.testiqo.exam.engine.dto.request.UpdateQuestionRequest;
import com.testiqo.exam.engine.handler.QuestionHandler;
import com.testiqo.exam.engine.utils.question.QuestionTestData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@ExtendWith(SpringExtension.class)
@WebMvcTest(QuestionController.class)
@Import(JsonTestConfig.class)
class QuestionControllerTest {

  @Autowired private MockMvc mockMvc;
  @MockBean private QuestionHandler questionHandler;

  @Test
  void save() throws Exception {
    when(questionHandler.save(any(QuestionRequest.class))).thenReturn(createBaseResponseForSave());
    final var requestBuilder =
        post("/api/question")
            .contentType(MediaType.APPLICATION_JSON)
            .content(QuestionTestData.saveRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.saveResponse()))
        .andReturn();
  }

  @Test
  void update() throws Exception {

    when(questionHandler.update(any(UpdateQuestionRequest.class)))
        .thenReturn(createBaseResponseForUpdate());
    final var requestBuilder =
        put("/api/question")
            .contentType(MediaType.APPLICATION_JSON)
            .content(QuestionTestData.updateRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.updateResponse()))
        .andReturn();
  }

  @Test
  void getByUid() throws Exception {

    when(questionHandler.getByUid(anyString())).thenReturn(createBaseResponseForGetByUid());

    final var requestBuilder =
        get("/api/question/72c0a068-1c49-4db7-a825-1e22f6fc2879")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.getByUidResponse()))
        .andReturn();
  }

  @Test
  void delete() throws Exception {
    when(questionHandler.delete(anyString())).thenReturn(createBaseResponseForDelete());
    final var requestBuilder =
        MockMvcRequestBuilders.patch("/api/question/72c0a068-1c49-4db7-a825-1e22f6fc2879")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.deleteResponse()))
        .andReturn();
  }

  @Test
  void fetchAll() throws Exception {
    when(questionHandler.fetchAll()).thenReturn(createBaseResponseForFetchAll());
    final var requestBuilder = get("/api/question").contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.fetchAllResponse()))
        .andReturn();
  }

  @Test
  void fetchByFilter() throws Exception {

    when(questionHandler.fetchByFilter(any(QuestionFilterRequest.class)))
        .thenReturn(createBaseResponseForFetchByFilter());
    final var requestBuilder =
        post("/api/question/filter")
            .contentType(MediaType.APPLICATION_JSON)
            .content(QuestionTestData.fetchByFilterRequest());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.fetchByFilterResponse()))
        .andReturn();
  }

  @Test
  void getByUidShouldReturnErrorMessageWhenQuestionNotFound() throws Exception {
    when(questionHandler.getByUid(anyString()))
        .thenReturn(createBaseResponseForIfQuestionNotExist());

    final var requestBuilder =
        get("/api/question/72c0a068-1c49-4db7-a825-1e22f6fc2879")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.questionNotExistResponse()))
        .andReturn();
  }

  @Test
  void fetchAllShouldReturnErrorMessageWhenQuestionNotFound() throws Exception {

    when(questionHandler.fetchAll()).thenReturn(createBaseResponseForIfQuestionNotExist());
    final var requestBuilder = get("/api/question").contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.questionNotExistResponse()))
        .andReturn();
  }

  @Test
  void deleteShouldReturnErrorMessageWhenQuestionNotFound() throws Exception {
    when(questionHandler.delete(anyString())).thenReturn(createBaseResponseForIfQuestionNotExist());
    final var requestBuilder =
        MockMvcRequestBuilders.patch("/api/question/72c0a068-1c49-4db7-a825-1e22f6fc2879")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(QuestionTestData.questionNotExistResponse()))
        .andReturn();
  }
}
