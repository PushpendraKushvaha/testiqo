package com.testiqo.exam.engine.entity;

import com.testiqo.exam.engine.enums.ResultCode;
import com.testiqo.exam.engine.exception.TestiqoException;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PreRemove;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.ToString.Exclude;
import org.springframework.util.CollectionUtils;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter
@Setter
@ToString
public class Domain {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String name;

  private String uid;

  @Exclude
  @OneToMany(mappedBy = "domain")
  private List<Question> questions;

  @OneToMany(mappedBy = "domain")
  private List<Topic> topics;

  @Exclude
  @OneToMany(mappedBy = "domain")
  private List<Exam> exams;

  @PreRemove
  public void checkAssociationBeforeRemoval() {
    if (!CollectionUtils.isEmpty(this.topics)) {
      throw new TestiqoException(
          ResultCode.INVALID_OPERATION.getValue(), "Can't remove a domain that has topic");
    } else if (!CollectionUtils.isEmpty(questions)) {
      throw new TestiqoException(
          ResultCode.INVALID_OPERATION.getValue(), "Can't remove a domain that has question");
    } else if (!CollectionUtils.isEmpty(exams)) {
      throw new TestiqoException(
          ResultCode.INVALID_OPERATION.getValue(), "Can't remove a domain that has exam");
    }
  }
}
