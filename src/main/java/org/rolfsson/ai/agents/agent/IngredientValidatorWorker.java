package org.rolfsson.ai.agents.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;


public interface IngredientValidatorWorker {
  @UserMessage("""
        You are an ingredient validator.
        Parse and validate the following ingredients: {{rawIngredients}}.
        Return a clean, comma-separated list of valid ingredients.
        Remove duplicates and fix spelling errors.
        Be concise.
        """)

  @Agent(
      outputKey = "validatedIngredients",
      description = "Validates and normalizes ingredient names"
  )
  String validateIngredients(@V("rawIngredients") String rawIngredients);
}
