package org.rolfsson.ai.agents.agent;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface NutritionAnalyzerWorker {
  @SystemMessage("""
        You are a nutrition calculator.
        You MUST include the complete recipe text first, then add nutrition analysis.
        Never skip the recipe section.
        """)

  @UserMessage("""
        Recipe to analyze:
        {{recipe}}
        
        IMPORTANT: Your response MUST include the recipe text first, then the nutrition analysis.
        
        Example of correct response format:
        
        **Scrambled Eggs Recipe**
        Ingredients: 2 eggs, butter, salt
        Instructions: Beat eggs, cook in butter...
        
        === NUTRITION ANALYSIS ===
        Calories per portion: 200
        Total portions: 1
        Total calories: 200
        Protein: 12g
        Carbs: 2g
        Fats: 14g
        
        === LOW-CALORIE SUGGESTIONS ===
        - Use cooking spray instead of butter
        - Use egg whites only
        
        Now, format your response exactly like the example above, starting with the recipe text.
        Low-calorie mode: {{minimizeCalories}}
        """)

  @Agent(
      outputKey = "nutritionInfo",
      description = "Analyzes nutritional content and calculates calories per portion"
  )
  String analyzeNutrition(@V("recipe") String recipe, @V("minimizeCalories") boolean minimizeCalories);
}
