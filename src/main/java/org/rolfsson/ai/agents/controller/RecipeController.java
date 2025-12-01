package org.rolfsson.ai.agents.controller;

import org.rolfsson.ai.agents.agent.of.agents.RecipeAssistant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recipe")
public class RecipeController {

  private static final Logger log = LoggerFactory.getLogger(RecipeController.class);
  private final RecipeAssistant recipeAssistant;

  public RecipeController(RecipeAssistant recipeAssistant) {
    this.recipeAssistant = recipeAssistant;
  }

  @PostMapping("/generate")
  public RecipeResponse generateRecipe(@RequestBody RecipeRequest request) {
    try {
      log.info("Generating recipe for ingredients: {}, minimize calories: {}",
               request.rawIngredients(), request.minimizeCalories());

      String result = recipeAssistant.createRecipe(request.rawIngredients(), request.minimizeCalories());

      return new RecipeResponse(result);
    } catch (Exception e) {
      log.error("Error generating recipe", e);
      throw new RuntimeException("Failed to generate recipe: " + e.getMessage(), e);
    }
  }

  public record RecipeRequest(String rawIngredients, boolean minimizeCalories) {

  }

  public record RecipeResponse(String recipe) {

  }
}
