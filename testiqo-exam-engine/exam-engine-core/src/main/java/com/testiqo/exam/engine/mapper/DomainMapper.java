package com.testiqo.exam.engine.mapper;

import com.testiqo.exam.engine.dto.request.DomainRequest;
import com.testiqo.exam.engine.dto.response.DomainResponse;
import com.testiqo.exam.engine.entity.Domain;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DomainMapper {

  @Mapping(target = "uid", expression = "java(java.util.UUID.randomUUID().toString())")
  Domain requestToEntity(DomainRequest request);

  DomainResponse entityToResponse(Domain domain);

  List<DomainResponse> entityToResponse(List<Domain> domainList);
}
