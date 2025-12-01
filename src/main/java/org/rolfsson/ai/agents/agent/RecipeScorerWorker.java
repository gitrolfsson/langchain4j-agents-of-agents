package org.rolfsson.ai.agents.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface RecipeScorerWorker {
  @UserMessage("""
        You are a recipe quality evaluator.
        Rate this recipe on a scale of 0.0 to 1.0 (decimal format) for each category.
        
        Recipe: {{recipe}}
        
        Return your evaluation in this EXACT format:
        - Clarity: 0.8
        - Ingredient Balance: 1.0
        - Cooking Time Realism: 0.7
        - Overall Feasibility: 0.9
        
        IMPORTANT:
        - Each score MUST be a decimal number between 0.0 and 1.0
        - Do NOT use fractions like 8/10
        - Use decimal format: 0.8 (not 8/10)
        - Be consistent with decimal notation
        
        Example of correct format:
        - Clarity: 0.8
        - Ingredient Balance: 1.0
        
        Example of WRONG format (do not use):
        - Clarity: 8/10
        - Ingredient Balance: **10/10**
        """)

  @Agent(
      outputKey = "score",
      description = "Scores recipe quality and feasibility"
  )
  String scoreRecipe(@V("recipe") String recipe);
}
