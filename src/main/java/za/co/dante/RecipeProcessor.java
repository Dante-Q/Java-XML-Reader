package za.co.dante;

import java.util.ArrayList;
import java.util.List;

public class RecipeProcessor {

    public List<String> buildOutput(Recipe recipe) {

        List<String> lines = new ArrayList<>();

        // 1. Recipe name
        lines.add("Recipe name - " + recipe.getName());

        // 2. Currency
        lines.add("Currency - " + recipe.getCurrency());

        double total = 0;

        // 3. Ingredients
        for (Recipe.Ingredient ingredient : recipe.getIngredient()) {

            String cleaned = ingredient.getPrice().replace(",", "");
            double price = Double.parseDouble(cleaned);

            total += price;

        lines.add(ingredient.getName() +
            " (R" + String.format("%.2f", price) + ")");
}
        // 4. Ingredient count
        lines.add(String.valueOf(recipe.getIngredient().size()));

        // 5. Total cost
        lines.add(String.format("%.2f", total));

        return lines;
    }
}
