package external;

import java.util.Map;

public class Recipe {
    Map<String, Integer> items;

    public Recipe(Map<String, Integer> items) {
        this.items = items;
    }

    public Map<String, Integer> getItems() {
        return items;
    }
}
