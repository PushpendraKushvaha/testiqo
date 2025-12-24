package com.testiqo.exam.engine.entity;

import com.testiqo.exam.engine.enums.ComplexityEnum;
import com.testiqo.exam.engine.enums.QuestionTypeEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.List;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.ToString.Exclude;
import org.hibernate.annotations.Where;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Where(clause = "is_deleted=false")
@ToString
public class Question extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String uid;

  private String question;

  @Enumerated(EnumType.STRING)
  private QuestionTypeEnum type;

  private Integer marks = 1;

  @OneToOne private Domain domain;

  @OneToOne private Topic topic;

  @Column(name = "is_theoretical", columnDefinition = "boolean default false")
  private boolean theoretical;

  @Column(name = "is_archive", columnDefinition = "boolean default false")
  private boolean archive;

  @Column(name = "is_deleted", columnDefinition = "boolean default false")
  private boolean deleted;

  @Enumerated(EnumType.STRING)
  private ComplexityEnum complexity;

  @Exclude
  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "question_id")
  private List<QuestionMcq> questionMcq;

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Question question1 = (Question) o;
    return uid.equals(question1.uid)
        && question.equals(question1.question)
        && type == question1.type
        && domain.equals(question1.domain)
        && complexity == question1.complexity;
  }

  @Override
  public int hashCode() {
    return Objects.hash(uid, question, type, domain, complexity);
  }
}
