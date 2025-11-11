package com.example.bfh.service;

import com.example.bfh.client.BfhClient;
import com.example.bfh.dto.GenerateWebhookRequest;
import com.example.bfh.dto.GenerateWebhookResponse;
import com.example.bfh.entity.RunLog;
import com.example.bfh.repo.RunLogRepository;
import com.example.bfh.util.SqlChooser;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AssessmentService {

  private final BfhClient client;
  private final RunLogRepository repo;

  @Value("${bfh.candidate.name}")  private String name;
  @Value("${bfh.candidate.regNo}") private String regNo;
  @Value("${bfh.candidate.email}") private String email;
  @Value("${bfh.finalSql:}")       private String configuredFinalSql;

  public void runOnce() {
    // 1) Generate webhook
    GenerateWebhookRequest req = GenerateWebhookRequest.builder()
        .name(name).regNo(regNo).email(email).build();

    GenerateWebhookResponse resp = client.generateWebhook(req);
    if (resp == null || resp.getWebhook() == null || resp.getAccessToken() == null) {
      throw new IllegalStateException("Invalid generateWebhook response. Check your details and connectivity.");
    }

    // 2) Decide final SQL
    String finalSql = SqlChooser.pick(regNo, configuredFinalSql);
    if (finalSql == null || finalSql.isBlank()) {
      throw new IllegalStateException("Final SQL is empty. Configure bfh.finalSql or fill SqlChooser.");
    }

    // (Optional) persist pre-submit
    RunLog log = RunLog.builder()
        .name(name).regNo(regNo).email(email)
        .webhook(resp.getWebhook())
        .accessToken(resp.getAccessToken())
        .finalQuery(finalSql)
        .createdAt(Instant.now())
        .build();
    repo.save(log);

    // 3) Submit final query with JWT in Authorization header
    String submissionResponse = client.submitFinalQuery(resp.getWebhook(), resp.getAccessToken(), finalSql);

    // Simple visibility in logs
    System.out.println("Submission response: " + submissionResponse);
  }
}
