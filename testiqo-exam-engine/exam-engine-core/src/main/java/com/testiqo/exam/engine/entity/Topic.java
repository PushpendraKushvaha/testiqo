package com.testiqo.exam.engine.entity;

import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PreRemove;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.CollectionUtils;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Topic {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @OneToOne private Domain domain;

  @OneToMany(mappedBy = "topic")
  private List<Question> questions;

  @PreRemove
  public void checkAssociationBeforeRemoval() {
    if (!CollectionUtils.isEmpty(questions)) {
      throw new TestiqoException(
          ResultCode.INVALID_OPERATION.getValue(), "Can't remove a topic that has question");
    }
  }

  private String uid;

  private String name;
}
