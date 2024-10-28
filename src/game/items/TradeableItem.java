package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;

/**
 * An abstract class representing an item that can be traded by actors in the game.
 *
 * This class extends {@link Item} and implements {@link Tradeable}, defining the essential
 * properties of tradeable items and incorporating the {@link Ability#CAN_TRADE} capability.
 * Each TradeableItem is assigned an itemId, which is set as the item's name.
 *
 * Subclasses are expected to implement the {@code trade} method, which specifies the
 * trade action's behavior when interacting with other actors on the map.
 *
 *
 * @author Tan Yan Yi
 */
public abstract class TradeableItem extends Item implements Tradeable {
    private final String itemId;

    /**
     * Constructor to create a TradeableItem with specified attributes.
     *
     * Initializes the item with its name, display character, portability, and the
     * {@code CAN_TRADE} capability, allowing it to be recognized in trade interactions.
     *
     * @param name the name of the item, used to initialize itemId
     * @param displayChar the character representing the item on the game map
     * @param portable whether the item can be carried by actors
     */
    public TradeableItem(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.addCapability(Ability.CAN_TRADE);
        this.itemId = name;
    }

    /**
     * Returns the unique identifier for this tradeable item.
     *
     * The itemId is set to the item's name upon construction, which helps in
     * uniquely identifying the item in trade-related operations.
     *
     * @return a {@code String} representing the itemId
     */
    public String getItemId() {
        return itemId;
    }

    /**
     * Executes the trade action for this item with the specified actor on the given map.
     * <p>
     * Implementing classes should define the trade behavior, detailing any items exchanged
     * or effects applied as a result of the trade.
     *
     * @param actor the {@link Actor} initiating the trade
     * @param map the {@link GameMap} where the trade is occurring
     * @return a {@code String} describing the result or outcome of the trade
     */
    @Override
    public abstract String trade(Actor actor, GameMap map);
}
