package provider;

import model.CoffeeType;
import model.Ingredient;
import java.util.Arrays;
import java.util.List;

public class InMemoryIngredientProvider implements IngredientProvider {
    @Override
    public List<Ingredient> getIngredients(CoffeeType type) {
        return switch (type) {
            case ESPRESSO -> Arrays.asList(new Ingredient("Coffee beans", 8), new Ingredient("Water", 30));
            case LATTE -> Arrays.asList(new Ingredient("Coffee beans", 8), new Ingredient("Milk", 150));
            case CAPPUCCINO -> Arrays.asList(new Ingredient("Coffee beans", 8), new Ingredient("Milk foam", 100));
        };
    }
}
