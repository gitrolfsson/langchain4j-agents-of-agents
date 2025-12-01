package org.rolfsson.ai.agents.agent.of.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.V;

public interface RecipeGeneratorAssistant {
  @Agent(
      outputKey = "recipe",
      description = "Creates a recipe from ingredients")
  String createRecipe(@V("validatedIngredients") String validatedIngredients, @V("minimizeCalories") boolean minimizeCalories);
}
