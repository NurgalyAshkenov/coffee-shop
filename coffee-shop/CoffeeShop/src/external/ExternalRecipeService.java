package external;

import java.util.Map;

public class ExternalRecipeService {
    public Recipe load(String id) {
        return switch (id) {
            case "espresso" -> new Recipe(Map.of("Coffee beans", 8, "Water", 30));
            case "latte" -> new Recipe(Map.of("Coffee beans", 8, "Milk", 150));
            case "cappuccino" -> new Recipe(Map.of("Coffee beans", 8, "Milk foam", 100));
            default -> throw new IllegalArgumentException("Unknown recipe: " + id);
        };
    }
}
