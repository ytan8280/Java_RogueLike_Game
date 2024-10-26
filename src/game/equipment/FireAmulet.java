package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;
import game.merchant.Buyable;
import game.merchant.Trader;

public class FireAmulet extends Accessory implements Buyable {
    public FireAmulet() {
        super("Fire Amulet", '¥', true);
    }

    @Override
    public void onEquip(Actor actor, GameMap map) {
        super.onEquip(actor, map);
        actor.addCapability(Ability.FIRE_RESISTANT);
    }

    @Override
    public void onUnequip(Actor actor, GameMap map) {
        super.onUnequip(actor, map);
        actor.removeCapability(Ability.FIRE_RESISTANT);
    }

    @Override
    public int getBuyPrice() {
        return 7;
    }

    @Override
    public String buy(Actor buyer, Trader seller, GameMap map) {
        buyer.addItemToInventory(this);
        seller.removeFromShop(this);
        buyer.deductBalance(getBuyPrice());
        return "";
    }
}
