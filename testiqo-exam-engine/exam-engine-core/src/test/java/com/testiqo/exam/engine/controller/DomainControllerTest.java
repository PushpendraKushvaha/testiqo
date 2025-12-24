package com.testiqo.exam.engine.controller;

import static com.testiqo.exam.engine.utils.BaseResponseUtil.createBaseResponseForDelete;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createBaseResponseForGetAllDomain;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createBaseResponseForIfDomainNotExist;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.createBaseResponseForSave;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.deleteResponse;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.domainNotExistResponse;
import static com.testiqo.exam.engine.utils.domain.DomainTestData.saveResponseJson;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.testiqo.exam.engine.TestConfiguration.JsonTestConfig;
import com.testiqo.exam.engine.dto.request.DomainRequest;
import com.testiqo.exam.engine.handler.DomainHandler;
import com.testiqo.exam.engine.utils.domain.DomainTestData;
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
@WebMvcTest(DomainController.class)
@Import(JsonTestConfig.class)
class DomainControllerTest {
  @Autowired private MockMvc mockMvc;
  @MockBean private DomainHandler domainHandler;

  @Test
  void save() throws Exception {
    when(domainHandler.save(any(DomainRequest.class))).thenReturn(createBaseResponseForSave());

    final var requestBuilder =
        post("/api/domain")
            .contentType(MediaType.APPLICATION_JSON)
            .content(DomainTestData.saveRequestJson());

    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(saveResponseJson()))
        .andReturn();
  }

  @Test
  void getAllDomain() throws Exception {
    when(domainHandler.getAllDomain()).thenReturn(createBaseResponseForGetAllDomain());
    final var requestBuilder = get("/api/domain").contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(DomainTestData.getAllDomainResponseJson()))
        .andReturn();
  }

  @Test
  void delete() throws Exception {
    when(domainHandler.delete(anyString())).thenReturn(createBaseResponseForDelete());
    final var requestBuilder =
        MockMvcRequestBuilders.delete("/api/domain/60cf1a80-5a96-4b5f-8d32-9e583fbc1c0e")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(deleteResponse()))
        .andReturn();
  }

  @Test
  void deleteIfDomainNotExist() throws Exception {
    when(domainHandler.delete(anyString())).thenReturn(createBaseResponseForIfDomainNotExist());
    final var requestBuilder =
        MockMvcRequestBuilders.delete("/api/domain/60cf1a80-5a96-4b5f-8d32-9e583fbc1c0e")
            .contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(domainNotExistResponse()))
        .andReturn();
  }

  @Test
  void getAllDomainShouldReturnNullIfNoDomainExist() throws Exception {
    when(domainHandler.getAllDomain()).thenReturn(createBaseResponseForIfDomainNotExist());
    final var requestBuilder = get("/api/domain").contentType(MediaType.APPLICATION_JSON);
    mockMvc
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().json(domainNotExistResponse()))
        .andReturn();
  }
}
