package com.example.bfh.startup;

import com.example.bfh.service.AssessmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssessmentRunner implements ApplicationRunner {

  private final AssessmentService service;

  @Override
  public void run(ApplicationArguments args) {
    service.runOnce();
  }
}
