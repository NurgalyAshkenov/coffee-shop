package provider;

import external.ExternalRecipeService;
import external.Recipe;
import model.CoffeeType;
import model.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExternalRecipeAdapter implements IngredientProvider {
    private ExternalRecipeService service;

    public ExternalRecipeAdapter(ExternalRecipeService service) {
        this.service = service;
    }

    @Override
    public List<Ingredient> getIngredients(CoffeeType type) {
        Recipe r = service.load(type.name().toLowerCase());
        List<Ingredient> list = new ArrayList<>();
        for (Map.Entry<String, Integer> e : r.getItems().entrySet()) {
            list.add(new Ingredient(e.getKey(), e.getValue()));
        }
        return list;
    }
}
