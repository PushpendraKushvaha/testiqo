package com.testiqo.exam.engine.entity;

import jakarta.persistence.MappedSuperclass;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@MappedSuperclass
public class BaseEntity {

  private String createdBy;

  private String updatedBy;

  private LocalDateTime createdDate;

  private LocalDateTime updatedDate;
}
