package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;
import game.merchant.Buyable;
import game.merchant.Trader;

/**
 * Class representing a Fire Amulet accessory that grants fire resistance to the actor.
 */
public class FireAmulet extends Accessory implements Buyable {
    /**
     * Constructor for FireAmulet.
     */
    public FireAmulet() {
        super("Fire Amulet", '¥', true);
    }

    /**
     * Adds fire resistance capability to the actor when equipped.
     *
     * @param actor the actor equipping the amulet
     * @param map   the map where the actor is located
     */
    @Override
    public void onEquip(Actor actor, GameMap map) {
        super.onEquip(actor, map);
        actor.addCapability(Ability.FIRE_RESISTANT);
    }

    /**
     * Removes fire resistance capability from the actor when unequipped.
     *
     * @param actor the actor unequipping the amulet
     * @param map   the map where the actor is located
     */
    @Override
    public void onUnequip(Actor actor, GameMap map) {
        super.onUnequip(actor, map);
        actor.removeCapability(Ability.FIRE_RESISTANT);
    }

    /**
     * Returns the buy price of the Fire Amulet.
     *
     * @return the price at which the amulet can be purchased
     */
    @Override
    public int getBuyPrice() {
        return 7;
    }

    /**
     * Executes the buying process for the Fire Amulet.
     *
     * @param buyer  the actor buying the amulet
     * @param seller the trader selling the amulet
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
