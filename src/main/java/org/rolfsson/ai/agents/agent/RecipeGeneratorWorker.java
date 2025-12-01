package org.rolfsson.ai.agents.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface RecipeGeneratorWorker {
  @UserMessage("""
        You are a creative chef.
        Create a simple recipe using one or more of these ingredients: {{validatedIngredients}}.
        Add new ingredients only if absolutely necessary for a complete recipe.
        Include recipe name, instructions, and estimated cooking time.
        Make it practical and achievable, focus on simplicity and short cooking time.
        
        Low-calorie requirement: {{minimizeCalories}}
        If the low-calorie requirement is true, make this a low-calorie recipe using cooking methods that minimize added fats and oils.
        """)

  @Agent(
      outputKey = "recipe",
      description = "Generates recipes based on available ingredients"
  )
  String generateRecipe(@V("validatedIngredients") String validatedIngredients, @V("minimizeCalories") boolean minimizeCalories);
}
