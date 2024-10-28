package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.equipment.EquipmentSlot;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;
import game.merchant.Buyable;
import game.merchant.Trader;

/**
 * Class representing Iron Leggings that provide defense points when equipped.
 */
public class IronLeggings extends Armour implements Buyable {
    private static final int DEFENCE_POINTS = 4;

    /**
     * Constructor for IronLeggings.
     */
    public IronLeggings() {
        super("Iron Leggings", 'l', true, EquipmentSlot.LEGGINGS, DEFENCE_POINTS);
    }

    /**
     * Returns the buy price of the Iron Leggings.
     *
     * @return the price at which the leggings can be purchased
     */
    @Override
    public int getBuyPrice() {
        return 7;
    }

    /**
     * Executes the buying process for the Iron Leggings.
     *
     * @param buyer  the actor buying the leggings
     * @param seller the trader selling the leggings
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
