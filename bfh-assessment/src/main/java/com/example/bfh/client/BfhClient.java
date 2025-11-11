package com.example.bfh.client;

import com.example.bfh.dto.GenerateWebhookRequest;
import com.example.bfh.dto.GenerateWebhookResponse;
import com.example.bfh.dto.FinalSubmissionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class BfhClient {

  private final WebClient webClient = WebClient.builder().build();

  @Value("${bfh.baseUrl}") private String baseUrl;
  @Value("${bfh.track}")   private String track;

  public GenerateWebhookResponse generateWebhook(GenerateWebhookRequest req) {
    String url = String.format("%s/generateWebhook/%s", baseUrl, track);
    return webClient.post()
        .uri(url)
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(req)
        .retrieve()
        .bodyToMono(GenerateWebhookResponse.class)
        .block();
  }

  public String submitFinalQuery(String webhookUrl, String jwt, String finalSql) {
    FinalSubmissionRequest body = FinalSubmissionRequest.builder()
        .finalQuery(finalSql)
        .build();

    return webClient.post()
        .uri(webhookUrl)
        .header(HttpHeaders.AUTHORIZATION, jwt)
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(body)
        .retrieve()
        .bodyToMono(String.class)
        .block();
  }
}
