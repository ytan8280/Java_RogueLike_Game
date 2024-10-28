package game.items;

import java.util.HashMap;
import java.util.Map;

/**
 * A registry for managing tradeable items in the game.
 * This class provides methods for registering tradeable items and retrieving them by their unique item ID.
 * The registry ensures that tradeable items can be easily accessed by their ID for trading actions.
 *
 * @author: Tan Yan Yi
 *
 */
public class TradeableItemRegistry {
    private static final Map<String, TradeableItem> TRADEABLE_ITEM_MAP = new HashMap<>();

    /**
     * Registers a tradeable item in the registry.
     * Adds the specified item to the registry, using its item ID as the key.
     *
     * @param item the tradeable item to register
     */
    public static void register(TradeableItem item) {
        TRADEABLE_ITEM_MAP.put(item.getItemId(), item);
    }

    /**
     * Retrieves a tradeable item by its item ID.
     * Looks up the item in the registry using the given item ID and returns it if found.
     *
     * @param itemId the unique identifier of the tradeable item to retrieve
     * @return the tradeable item corresponding to the specified ID, or {@code null} if not found
     */
    public static TradeableItem getTradeableItemById(String itemId) {
        return TRADEABLE_ITEM_MAP.get(itemId);
    }
}
