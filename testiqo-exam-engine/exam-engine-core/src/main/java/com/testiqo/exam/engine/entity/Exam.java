package com.testiqo.exam.engine.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.Where;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Where(clause = "is_deleted=false")
public class Exam extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String name;

  private String uid;

  private String description;

  private Integer duration;

  private Integer totalMarks;

  private Double passMarks;

  private String examCode;

  @OneToOne Domain domain;

  @Column(name = "is_archive", columnDefinition = "boolean default false")
  private boolean archive;

  @Column(name = "is_deleted", columnDefinition = "boolean default false")
  private boolean deleted;

  @Column(name = "negative_scoring_enabled", columnDefinition = "boolean default false")
  private boolean negativeScoringEnabled;

  private double deductionMarks = 0.0;
}
