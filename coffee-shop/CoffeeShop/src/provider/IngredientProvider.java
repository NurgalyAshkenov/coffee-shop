package provider;

import model.CoffeeType;
import model.Ingredient;
import java.util.List;

public interface IngredientProvider {
    List<Ingredient> getIngredients(CoffeeType type);
}
