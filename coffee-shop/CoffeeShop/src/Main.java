import model.CoffeeType;
import model.Ingredient;
import provider.ExternalRecipeAdapter;
import provider.IngredientProvider;
import external.ExternalRecipeService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        IngredientProvider provider = new ExternalRecipeAdapter(new ExternalRecipeService());

        List<Ingredient> latte = provider.getIngredients(CoffeeType.LATTE);
        System.out.println("Latte recipe:");
        latte.forEach(System.out::println);
    }
}
