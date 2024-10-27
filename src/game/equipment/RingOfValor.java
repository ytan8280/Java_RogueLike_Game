package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Buyable;
import game.merchant.Trader;

/**
 * Class representing a Ring of Valor accessory that boosts the actor's damage.
 */
public class RingOfValor extends Accessory implements Buyable {
    private static final float DAMAGE_MULTIPLIER_BOOST = 0.25f;
    private static final float BASE_DAMAGE_MULTIPLIER = 1f;

    /**
     * Constructor for RingOfValor.
     */
    public RingOfValor() {
        super("Ring of Valor", '¤', true);
    }

    /**
     * Increases the actor's damage multiplier when equipped.
     *
     * @param actor the actor equipping the ring
     * @param map   the map where the actor is located
     */
    @Override
    public void onEquip(Actor actor, GameMap map) {
        super.onEquip(actor, map);
        actor.increaseDamageMultiplier(DAMAGE_MULTIPLIER_BOOST);
    }

    /**
     * Resets the actor's damage multiplier when unequipped.
     *
     * @param actor the actor unequipping the ring
     * @param map   the map where the actor is located
     */
    @Override
    public void onUnequip(Actor actor, GameMap map) {
        super.onUnequip(actor, map);
        actor.updateDamageMultiplier(BASE_DAMAGE_MULTIPLIER);
    }

    /**
     * Returns the buy price of the Ring of Valor.
     *
     * @return the price at which the ring can be purchased
     */
    @Override
    public int getBuyPrice() {
        return 12;
    }

    /**
     * Executes the buying process for the Ring of Valor.
     *
     * @param buyer  the actor buying the ring
     * @param seller the trader selling the ring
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
