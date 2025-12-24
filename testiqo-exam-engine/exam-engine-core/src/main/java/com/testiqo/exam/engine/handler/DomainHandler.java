package com.testiqo.exam.engine.handler;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.dto.request.DomainRequest;
import com.testiqo.exam.engine.dto.response.DomainResponse;
import com.testiqo.exam.engine.entity.Domain;
import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import com.testiqo.exam.engine.mapper.DomainMapper;
import com.testiqo.exam.engine.service.DomainService;
import com.testiqo.exam.engine.utils.Constant;
import java.util.List;
import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

@Service
public class DomainHandler {

  private final DomainService domainService;

  private final DomainMapper domainMapper;

  private final MessageSource messageSource;

  DomainHandler(
      final DomainService domainService,
      final DomainMapper domainMapper,
      final MessageSource messageSource) {
    this.domainService = domainService;
    this.domainMapper = domainMapper;
    this.messageSource = messageSource;
  }

  public BaseResponse<DomainResponse> save(DomainRequest request) {
    Domain domain = domainService.save(domainMapper.requestToEntity(request));
    DomainResponse response = domainMapper.entityToResponse(domain);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.saved.response",
            new String[] {Constant.DOMAIN, request.name()},
            Locale.getDefault()),
        response);
  }

  public BaseResponse<List<DomainResponse>> getAllDomain() {
    List<Domain> domainList = domainService.findAll();
    if (domainList.isEmpty()) {
      throw new TestiqoException(
          ResultCode.DOMAIN_NOT_FOUND.getValue(),
          messageSource.getMessage(
              "api.no.data.found", new String[] {Constant.DOMAIN}, Locale.getDefault()));
    }
    List<DomainResponse> domainResponseList = domainMapper.entityToResponse(domainList);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage("api.success.response", new String[] {}, Locale.getDefault()),
        domainResponseList);
  }

  public BaseResponse<Void> delete(String uid) {
    domainService.delete(uid);
    return new BaseResponse<>(
        ResultCode.SUCCESS.getValue(),
        messageSource.getMessage(
            "api.successfully.deleted.response",
            new String[] {Constant.DOMAIN},
            Locale.getDefault()));
  }
}
