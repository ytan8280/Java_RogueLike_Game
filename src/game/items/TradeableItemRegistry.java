package game.items;

import java.util.HashMap;
import java.util.Map;

public class TradeableItemRegistry {
    private static final Map<String, TradeableItem> TRADEABLE_ITEM_MAP = new HashMap<>();

    // Method to add items to the tradeable registry
    public static void register(TradeableItem item) {
        TRADEABLE_ITEM_MAP.put(item.getItemId(), item);
    }

    // Method to retrieve a tradeable item by its ID
    public static TradeableItem getTradeableItemById(String itemId) {
        return TRADEABLE_ITEM_MAP.get(itemId);
    }
}
