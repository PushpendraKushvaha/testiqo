package com.testiqo.exam.engine.controller;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.DomainRequest;
import com.testiqo.exam.engine.dto.response.DomainResponse;
import com.testiqo.exam.engine.handler.DomainHandler;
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
@RequestMapping("/api/domain")
public class DomainController {
  private final DomainHandler domainHandler;

  DomainController(final DomainHandler domainHandler) {
    this.domainHandler = domainHandler;
  }

  @PostMapping()
  public BaseResponse<DomainResponse> save(@Valid @RequestBody DomainRequest domainRequest) {
    return domainHandler.save(domainRequest);
  }

  @GetMapping()
  public BaseResponse<List<DomainResponse>> getAllDomain() {
    return domainHandler.getAllDomain();
  }

  @DeleteMapping("/{uid}")
  public BaseResponse<Void> delete(@PathVariable String uid) {
    return domainHandler.delete(uid);
  }
}
