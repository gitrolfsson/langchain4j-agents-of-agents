package org.rolfsson.ai.agents.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface RecipeRefinerWorker {
  @UserMessage("""
        You are a recipe improvement specialist.
        This recipe scored {{score}} out of 1.0.
        Improve it by adding one ingredient.
        Then rewrite the recipe in a more structured format.
        - Clear instructions
        - Adjusting measurements
        - Simplifying steps if possible.
        
        Current recipe: {{recipe}}
        
        Return the improved recipe.
        """)

  @Agent(
      outputKey = "recipe",
      description = "Refines recipes to improve quality"
  )
  String refineRecipe(@V("recipe") String recipe, @V("score") double score);
}
