package org.rolfsson.ai.agents.config;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.model.ollama.OllamaChatModel;
import org.rolfsson.ai.agents.agent.IngredientValidatorWorker;
import org.rolfsson.ai.agents.agent.NutritionAnalyzerWorker;
import org.rolfsson.ai.agents.agent.RecipeGeneratorWorker;
import org.rolfsson.ai.agents.agent.RecipeRefinerWorker;
import org.rolfsson.ai.agents.agent.RecipeScorerWorker;
import org.rolfsson.ai.agents.agent.ScoreExtractorWorker;
import org.rolfsson.ai.agents.agent.of.agents.RecipeAssistant;
import org.rolfsson.ai.agents.agent.of.agents.RecipeGeneratorAssistant;
import org.rolfsson.ai.agents.service.Loops;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AgentConfig {

  @Bean
  public RecipeAssistant recipeAssistant(
      IngredientValidatorWorker validatorWorker,
      RecipeGeneratorAssistant recipeGeneratorAssistant,
      NutritionAnalyzerWorker nutritionAnalyzerWorker) {
    return AgenticServices
        .sequenceBuilder(RecipeAssistant.class)
        .subAgents(validatorWorker, recipeGeneratorAssistant, nutritionAnalyzerWorker)
        .outputKey("nutritionInfo")  // Must match NutritionAnalyzerWorker's outputKey
        .build();
  }

  @Bean
  public RecipeGeneratorAssistant recipeGeneratorAssistant(
      RecipeGeneratorWorker recipeGeneratorWorker,
      @Qualifier("recipeReviewLoop") UntypedAgent recipeReviewLoop) {
    return AgenticServices
        .sequenceBuilder(RecipeGeneratorAssistant.class)
        .subAgents(recipeGeneratorWorker, recipeReviewLoop)
        .outputKey("recipe")
        .build();
  }

  @Bean("recipeReviewLoop")
  public UntypedAgent recipeReviewLoop(
      RecipeScorerWorker scorerWorker,
      ScoreExtractorWorker scoreExtractorWorker,
      RecipeRefinerWorker refinerWorker) {
    return Loops.buildRecipeRefinementLoop(scorerWorker, scoreExtractorWorker, refinerWorker);
  }

  @Bean
  public RecipeGeneratorWorker recipeGeneratorWorker(OllamaChatModel workerModel) {
    return AgenticServices.agentBuilder(RecipeGeneratorWorker.class)
        .chatModel(workerModel)
        .build();
  }

  @Bean
  public RecipeScorerWorker recipeScorerWorker(OllamaChatModel workerModel) {
    return AgenticServices.agentBuilder(RecipeScorerWorker.class)
        .chatModel(workerModel)
        .build();
  }

  @Bean
  public ScoreExtractorWorker scoreExtractorWorker(OllamaChatModel numericExtractorModel) {
    return AgenticServices.agentBuilder(ScoreExtractorWorker.class)
        .chatModel(numericExtractorModel)
        .build();
  }

  @Bean
  public RecipeRefinerWorker recipeRefinerWorker(OllamaChatModel workerModel) {
    return AgenticServices.agentBuilder(RecipeRefinerWorker.class)
        .chatModel(workerModel)
        .build();
  }

  @Bean
  public IngredientValidatorWorker ingredientValidatorWorker(OllamaChatModel workerModel) {
    return AgenticServices.agentBuilder(IngredientValidatorWorker.class)
        .chatModel(workerModel)
        .build();
  }

  @Bean
  public NutritionAnalyzerWorker nutritionAnalyzerWorker(OllamaChatModel workerModel) {
    return AgenticServices.agentBuilder(NutritionAnalyzerWorker.class)
        .chatModel(workerModel)
        .build();
  }
}
