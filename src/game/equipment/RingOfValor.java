package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Buyable;
import game.merchant.Trader;

public class RingOfValor extends Accessory implements Buyable {
    private static final float DAMAGE_MULTIPLIER_BOOST = 0.25f;
    private static final float BASE_DAMAGE_MULTIPLIER = 1f;

    public RingOfValor() {
        super("Ring of Valor", '¤', true);
    }

    @Override
    public void onEquip(Actor actor, GameMap map) {
        super.onEquip(actor, map);
        actor.increaseDamageMultiplier(DAMAGE_MULTIPLIER_BOOST);
    }

    @Override
    public void onUnequip(Actor actor, GameMap map) {
        super.onUnequip(actor, map);
        actor.updateDamageMultiplier(BASE_DAMAGE_MULTIPLIER);
    }

    @Override
    public int getBuyPrice() {
        return 12;
    }

    @Override
    public String buy(Actor buyer, Trader seller, GameMap map) {
        buyer.addItemToInventory(this);
        seller.removeFromShop(this);
        buyer.deductBalance(getBuyPrice());
        return "";
    }
}
