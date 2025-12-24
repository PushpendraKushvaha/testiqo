package com.testiqo.exam.engine.controller;

import static com.testiqo.exam.engine.utils.BaseResponseUtil.createBaseResponseForDelete;
import static com.testiqo.exam.engine.utils.topic.TopicTestData.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.testiqo.exam.engine.TestConfiguration.JsonTestConfig;
import com.testiqo.exam.engine.dto.request.TopicRequest;
import com.testiqo.exam.engine.handler.TopicHandler;
import com.testiqo.exam.engine.utils.topic.TopicTestData;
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
@WebMvcTest(TopicController.class)
@Import(JsonTestConfig.class)
class TopicControllerTest {

  @Autowired private MockMvc mockMvc;
  @MockBean TopicHandler topicHandler;

  @Test
  void save() throws Exception {
    when(topicHandler.save(any(TopicRequest.class))).thenReturn(createBaseResponseForSave());
    final var requestBuilder =
        post("/api/topic")
            .contentType(MediaType.APPLICATION_JSON)
            .content(TopicTestData.saveRequestJson());
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(TopicTestData.saveResponse()))
        .andReturn();
  }

  @Test
  void getByDomainUid() throws Exception {
    when(topicHandler.getByDomainUid(anyString()))
        .thenReturn(createBaseResponseForGetByDomainUid());
    final var requestBuilder =
        MockMvcRequestBuilders.get("/api/topic/domain/1234z637-c6c1-4dc3-9755-9f6ad974d70b")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(TopicTestData.getByDomainUidResponse()))
        .andReturn();
  }

  @Test
  void getAll() throws Exception {
    when(topicHandler.getAll()).thenReturn(createBaseResponseForGetAll());
    final var requestBuilder =
        MockMvcRequestBuilders.get("/api/topic").contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(TopicTestData.getAllResponse()))
        .andReturn();
  }

  @Test
  void delete() throws Exception {
    when(topicHandler.delete(anyString())).thenReturn(createBaseResponseForDelete());
    final var requestBuilder =
        MockMvcRequestBuilders.delete("/api/topic/828dc55b-0089-4213-91e8-0406a00a53c3")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(TopicTestData.deleteResponse()))
        .andReturn();
  }

  @Test
  void getByDomainUidIfNotExist() throws Exception {
    when(topicHandler.getByDomainUid(anyString()))
        .thenReturn(createBaseResponseForIfTopicNotExist());
    final var requestBuilder =
        MockMvcRequestBuilders.get("/api/topic/domain/3fe757c8-090c-44de-8b36-7c9eb7b749a0")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(TopicTestData.ifTopicNotExistResponse()))
        .andReturn();
  }

  @Test
  void deleteTopiIfNotExist() throws Exception {
    when(topicHandler.delete(anyString())).thenReturn(createBaseResponseForIfTopicNotExist());
    final var requestBuilder =
        MockMvcRequestBuilders.delete("/api/topic/828dc55b-0089-4213-91e8-0406a00a53c3")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(TopicTestData.ifTopicNotExistResponse()))
        .andReturn();
  }
}
