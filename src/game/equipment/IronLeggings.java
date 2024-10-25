package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;
import game.merchant.Buyable;
import game.merchant.Trader;

public class IronLeggings extends Leggings implements Buyable {
    private static final int DEFENCE_POINTS = 4;

    public IronLeggings() {
        super("Iron Leggings", 'l', true);
    }

    @Override
    public void onEquip(Actor actor, GameMap map) {
        super.onEquip(actor, map);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.DEFENCE, ActorAttributeOperations.INCREASE, DEFENCE_POINTS);
    }

    @Override
    public void onUnequip(Actor actor, GameMap map) {
        super.onUnequip(actor, map);
        actor.modifyAttributeMaximum(ExtendedBaseActorAttributes.DEFENCE, ActorAttributeOperations.DECREASE, DEFENCE_POINTS);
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
