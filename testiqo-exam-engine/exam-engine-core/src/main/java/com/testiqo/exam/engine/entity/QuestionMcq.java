package com.testiqo.exam.engine.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity(name = "question_mcq")
public class QuestionMcq {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String uid;

  private String option;

  @Column(name = "is_answer", columnDefinition = "boolean default false")
  private boolean answer;

  public QuestionMcq(String uid, String option, boolean answer) {
    this.uid = uid;
    this.option = option;
    this.answer = answer;
  }
}
