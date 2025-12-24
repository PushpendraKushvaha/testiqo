package com.testiqo.exam.engine.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class ExamResultQuestion {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String uid;
  @OneToOne private Question question;

  private int questionNo;

  @Column(name = "is_skipped", columnDefinition = "boolean default false")
  private boolean skipped;

  @Column(name = "is_review_required", columnDefinition = "boolean default false")
  private boolean reviewRequired;

  @OneToOne private Exam exam;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "exam_result_question_id")
  private List<ExamQuestionAnswers> examQuestionAnswers;
}
