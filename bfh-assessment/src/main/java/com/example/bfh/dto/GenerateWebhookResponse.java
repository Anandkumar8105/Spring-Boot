package com.example.bfh.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class GenerateWebhookResponse {
  private String webhook;
  private String accessToken;
}
