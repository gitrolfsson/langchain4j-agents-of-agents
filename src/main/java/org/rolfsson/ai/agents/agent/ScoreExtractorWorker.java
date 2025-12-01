package org.rolfsson.ai.agents.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface ScoreExtractorWorker {
  @SystemMessage("""
        You are a score extraction tool.
        You MUST output ONLY a decimal number between 0.0 and 1.0.
        Do NOT output any text, explanation, thinking process, or formatting.
        Your response must be a single floating point number and nothing else.
        Example valid response: 0.85
        """)

  @UserMessage("""
        Calculate the average of these scores: {{score}}
        
        Instructions:
        - Find all decimal scores (e.g., 0.8, 0.9, 0.7, 1.0)
        - If you see X/10 format, convert to decimal: 8/10 = 0.8
        - Calculate the average of all scores
        - Return ONLY the average as a decimal number
        
        Example: For scores 0.8, 0.9, 0.7, 1.0 → return 0.85
        """)

  @Agent(
      outputKey = "score",
      description = "Score extractor from text"
  )
  double scoreRecipe(@V("score") String score);
}
