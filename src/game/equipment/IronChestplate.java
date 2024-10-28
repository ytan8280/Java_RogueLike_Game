package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;
import game.merchant.Buyable;
import game.merchant.Trader;

/**
 * Class representing an Iron Chestplate that provides defense points when equipped.
 */
public class IronChestplate extends Chestplate implements Buyable {
    private static final int DEFENCE_POINTS = 5;

    /**
     * Constructor for IronChestplate.
     */
    public IronChestplate() {
        super("Iron Chestplate", 'T', true);
    }

    /**
     * Increases the actor's defense points when equipped.
     *
     * @param actor the actor equipping the chestplate
     * @param map   the map where the actor is located
     */
    @Override
    public void onEquip(Actor actor, GameMap map) {
        super.onEquip(actor, map);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.DEFENCE, ActorAttributeOperations.INCREASE, DEFENCE_POINTS);
    }

    /**
     * Decreases the actor's defense points when unequipped.
     *
     * @param actor the actor unequipping the chestplate
     * @param map   the map where the actor is located
     */
    @Override
    public void onUnequip(Actor actor, GameMap map) {
        super.onUnequip(actor, map);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.DEFENCE, ActorAttributeOperations.DECREASE, DEFENCE_POINTS);
    }

    /**
     * Returns the buy price of the Iron Chestplate.
     *
     * @return the price at which the chestplate can be purchased
     */
    @Override
    public int getBuyPrice() {
        return 15;
    }

    /**
     * Executes the buying process for the Iron Chestplate.
     *
     * @param buyer  the actor buying the chestplate
     * @param seller the trader selling the chestplate
     * @param map    the map where the transaction takes place
     * @return an empty string (indicating no specific message)
     */
    @Override
    public String buy(Actor buyer, Trader seller, GameMap map) {
        buyer.addItemToInventory(this);
        seller.removeFromShop(this);
        buyer.deductBalance(getBuyPrice());
        return "";
    }
}
