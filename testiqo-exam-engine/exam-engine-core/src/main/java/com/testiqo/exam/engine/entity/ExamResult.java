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
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class ExamResult {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String uid;

  private String candidate;

  private String email;

  private Double marks;

  @Column(name = "is_pass", columnDefinition = "boolean default false")
  private boolean passed;

  @OneToOne private Exam exam;

  private LocalDateTime startTime;

  private LocalDateTime endTime;

  @Column(name = "is_agree", columnDefinition = "boolean default false")
  private boolean agree;

//  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
//  @JoinColumn(name = "exam_result_id")
//  private List<ExamQuestionAnswers> examResultDetails;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinColumn(name = "exam_result_id")
  private List<ExamResultQuestion> examResultQuestions;
}
