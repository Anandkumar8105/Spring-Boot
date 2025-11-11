package com.example.bfh.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RunLog {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;
  private String regNo;
  private String email;

  private String webhook;
  @Column(length = 4096)
  private String accessToken;

  @Column(length = 8000)
  private String finalQuery;

  private Instant createdAt;
}
