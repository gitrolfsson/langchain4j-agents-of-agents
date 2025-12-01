package org.rolfsson.ai.agents.agent.of.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;

public interface RecipeAssistant {
  @Agent(
      outputKey = "nutritionInfo",
      description = "Creates recipes from ingredients with nutritional analysis")
  String createRecipe(@V("rawIngredients") String rawIngredients, @V("minimizeCalories") boolean minimizeCalories);
}
