package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.equipment.EquipmentSlot;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;
import game.merchant.Buyable;
import game.merchant.Trader;

/**
 * Class representing an Iron Helmet that provides defense points when equipped.
 */
public class IronHelmet extends Armour implements Buyable {
    private static final int DEFENCE_POINTS = 3;

    /**
     * Constructor for IronHelmet.
     */
    public IronHelmet() {
        super("Iron Helmet", '⛑', true, EquipmentSlot.HELMET, DEFENCE_POINTS);
    }

    /**
     * Returns the buy price of the Iron Helmet.
     *
     * @return the price at which the helmet can be purchased
     */
    @Override
    public int getBuyPrice() {
        return 5;
    }

    /**
     * Executes the buying process for the Iron Helmet.
     *
     * @param buyer  the actor buying the helmet
     * @param seller the trader selling the helmet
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
