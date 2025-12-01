package org.rolfsson.ai.agents.service;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.scope.AgenticScope;
import org.rolfsson.ai.agents.agent.RecipeRefinerWorker;
import org.rolfsson.ai.agents.agent.RecipeScorerWorker;
import org.rolfsson.ai.agents.agent.ScoreExtractorWorker;

public class Loops {

  public static UntypedAgent buildRecipeRefinementLoop(
      RecipeScorerWorker scorerWorker,
      ScoreExtractorWorker scoreExtractorWorker,
      RecipeRefinerWorker refinerWorker) {
    return AgenticServices
        .loopBuilder()
        .subAgents(scorerWorker, scoreExtractorWorker, refinerWorker) // score -> refine -> score -> ...
        .maxIterations(3)
        .exitCondition(Loops::exitWhenRecipeGoodEnough)
        .build();
  }

  private static boolean exitWhenRecipeGoodEnough(AgenticScope scope) {
    try {
      double score = scope.readState("score", 0.0);
      System.out.println("Recipe quality score = " + score);
      return score >= 0.8;
    } catch (Exception e) {
      System.err.println("Error reading score from scope: " + e.getMessage());
      return false;
    }
  }
}
