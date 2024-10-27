package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.effects.Regeneration;
import game.weapons.FurnaceEngine;

/**
 * Represents the "Remembrance of the Furnace Golem," a unique tradeable item.
 * When traded, it grants the actor a Furnace Engine weapon and applies a regeneration effect.
 *
 * This item will be removed from the actor's inventory upon trading, and the actor will receive the new item
 * along with a status effect that provides gradual health regeneration.
 *
 * @author Tan Yan Yi
 *
 */
public class RemembranceOfFurnaceGolem extends TradeableItem {

    /**
     * Constructor for RemembranceOfFurnaceGolem.
     * Initializes the item with a name, display character, and registers it in the tradeable item registry.
     */
    public RemembranceOfFurnaceGolem() {
        super("Remembrance of the Furnace Golem", '*', true);
        TradeableItemRegistry.register(this);
    }

    /**
     * Executes the trade action for this item.
     * Upon trading, this item is removed from the actor's inventory, the actor receives a Furnace Engine,
     * and a Regeneration effect is applied to the actor to gradually restore health.
     *
     * @param actor the {@link Actor} initiating the trade
     * @param map the {@link GameMap} where the trade is taking place
     * @return a string message detailing the result of the trade, including the item and effect received
     */
    @Override
    public String trade(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        actor.addStatusEffect(new Regeneration());
        actor.addItemToInventory(new FurnaceEngine(null));
        return actor + " traded " + this + " for Furnace Engine.\n" + this + " has been removed from " + actor + "'s inventory.\n"
                + "Furnace Engine is added to " + actor + "'s inventory. " + actor + " feels rejuvenated.";
    }

}
