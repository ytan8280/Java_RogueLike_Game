package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.equipment.EquipmentSlot;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;
import game.merchant.Buyable;
import game.merchant.Trader;

/**
 * Class representing Iron Boots that provide defense points when equipped.
 */
public class IronBoots extends Armour implements Buyable {
    private static final int DEFENCE_POINTS = 3;

    /**
     * Constructor for IronBoots.
     */
    public IronBoots() {
        super("Iron Boots", 'b', true, EquipmentSlot.BOOTS, DEFENCE_POINTS);
    }

    /**
     * Returns the buy price of the Iron Boots.
     *
     * @return the price at which the boots can be purchased
     */
    @Override
    public int getBuyPrice() {
        return 3;
    }

    /**
     * Executes the buying process for the Iron Boots.
     *
     * @param buyer  the actor buying the boots
     * @param seller the trader selling the boots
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
