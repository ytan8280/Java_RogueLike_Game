package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.powers.DivinePowerManager;
import game.powers.Wind;
import game.weapons.DivineBeastHead;

/**
 * Represents the "Remembrance of the Dancing Lion," a unique tradeable item.
 * This item, when traded, grants the actor a Divine Beast Head item, and increases the actor's maximum health and mana.
 *
 * Upon trading, this item will be removed from the actor's inventory and the specified attributes will be increased.
 *
 * @author Tan Yan Yi
 *
 */
public class RemembranceOfTheDancingLion extends TradeableItem {
    private final int MAX_HIT_POINTS_INCREASES = 50;
    private final int MAX_MANA_INCREASES = 100;

    /**
     * Constructor for RemembranceOfTheDancingLion.
     * Initializes the item with a name, display character, and registers it in the tradeable item registry.
     */
    public RemembranceOfTheDancingLion() {
        super("Remembrance of the Dancing Lion", '*', true);
        TradeableItemRegistry.register(this);
    }

    /**
     * Executes the trade action for this item.
     * Upon trading, this item is removed from the actor's inventory, and the actor's maximum health and mana are increased.
     * A Divine Beast Head item with a Wind divine power is also added to the actor's inventory.
     *
     * @param actor the {@link Actor} initiating the trade
     * @param map the {@link GameMap} where the trade is taking place
     * @return a string message detailing the result of the trade, including the attribute increases and item exchange
     */
    @Override
    public String trade(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, MAX_HIT_POINTS_INCREASES);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MAX_MANA_INCREASES);

        DivinePowerManager divinePowerManager = new DivinePowerManager(new Wind());
        actor.addItemToInventory(new DivineBeastHead(null, divinePowerManager));
        return actor + " traded " + this + " for Divine Beast Head.\n" + this + " has been removed from " + actor + "'s inventory.\n"
                + "Divine Beast Head is added to " + actor + "'s inventory.\n" + actor + "'s maximum health and mana has been increased by "
                + MAX_HIT_POINTS_INCREASES + " and " + MAX_MANA_INCREASES + " points.";
    }
}
