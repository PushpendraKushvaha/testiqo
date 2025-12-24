package com.testiqo.exam.engine.controller;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.TopicRequest;
import com.testiqo.exam.engine.dto.response.TopicResponse;
import com.testiqo.exam.engine.handler.TopicHandler;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/topic")
public class TopicController {
  private final TopicHandler topicHandler;

  TopicController(final TopicHandler topicHandler) {
    this.topicHandler = topicHandler;
  }

  @PostMapping
  public BaseResponse<TopicResponse> save(@Valid @RequestBody TopicRequest request) {
    return topicHandler.save(request);
  }

  @GetMapping("/domain/{uid}")
  public BaseResponse<List<TopicResponse>> getByDomainUid(@PathVariable String uid) {
    return topicHandler.getByDomainUid(uid);
  }

  @GetMapping
  public BaseResponse<List<TopicResponse>> getAll() {
    return topicHandler.getAll();
  }

  @DeleteMapping("/{uid}")
  public BaseResponse<Void> delete(@PathVariable String uid) {
    return topicHandler.delete(uid);
  }
}
