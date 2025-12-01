package org.rolfsson.ai.agents.config;

import dev.langchain4j.model.ollama.OllamaChatModel;
import java.time.Duration;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LlmConfig {

  @Bean
  public OllamaChatModel workerModel(
      @Value("${ollama.baseUrl}") String baseUrl,
      @Value("${ollama.model}") String modelName,
      @Value("${ollama.timeout.minutes:10}") int timeoutMinutes
                                      ) {
    return OllamaChatModel.builder()
        .baseUrl(baseUrl)
        .modelName(modelName)
        .temperature(0.7)
        .timeout(Duration.ofMinutes(timeoutMinutes))
        .maxRetries(3)
        .returnThinking(false)
        .stop(List.of("<|END_RESPONSE|>", "<|end|>", "<|eot_id|>"))
        .logRequests(true)
        .logResponses(true)
        .build();
  }

  @Bean
  public OllamaChatModel plannerModel(
      @Value("${ollama.baseUrl}") String baseUrl,
      @Value("${ollama.model}") String modelName,
      @Value("${ollama.timeout.minutes:10}") int timeoutMinutes) {
    // Command-R7B with low temperature for better JSON formatting
    return OllamaChatModel.builder()
        .baseUrl(baseUrl)
        .modelName(modelName)
        .temperature(0.1)  // Lower temperature for more deterministic JSON output
        .timeout(Duration.ofMinutes(timeoutMinutes))
        .maxRetries(3)
        .returnThinking(false)
        .stop(List.of("<|END_RESPONSE|>", "<|end|>", "<|eot_id|>"))
        .logRequests(true)
        .logResponses(true)
        .build();
  }

  @Bean
  public OllamaChatModel numericExtractorModel(
      @Value("${ollama.baseUrl}") String baseUrl,
      @Value("${ollama.extractorModel:llama3.2:1b}") String extractorModelName,
      @Value("${ollama.timeout.minutes:10}") int timeoutMinutes) {
    // Simple model for deterministic numeric extraction (no reasoning/thinking)
    return OllamaChatModel.builder()
        .baseUrl(baseUrl)
        .modelName(extractorModelName)
        .temperature(0.0)  // Deterministic output
        .timeout(Duration.ofMinutes(timeoutMinutes))
        .maxRetries(3)
        .stop(List.of("<|END_RESPONSE|>", "<|end|>", "<|eot_id|>"))
        .logRequests(true)
        .logResponses(true)
        .build();
  }
}
