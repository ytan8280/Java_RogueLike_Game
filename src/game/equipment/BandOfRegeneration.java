package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Buyable;
import game.merchant.Trader;

import java.util.Random;

public class BandOfRegeneration extends Accessory implements Buyable {
    private static final int HEALING_CHANCE = 10;
    private static final int HEALING_AMOUNT = 5;

    public BandOfRegeneration() {
        super("Band of Regeneration", 'ö', true);
    }

    @Override
    public void tickEquipped(Actor actor, GameMap map) {
        if (new Random().nextInt(0, 100) < HEALING_CHANCE) {
            actor.heal(HEALING_AMOUNT);
        }
    }

    @Override
    public int getBuyPrice() {
        return 15;
    }

    @Override
    public String buy(Actor buyer, Trader seller, GameMap map) {
        buyer.addItemToInventory(this);
        seller.removeFromShop(this);
        buyer.deductBalance(getBuyPrice());
        return "";
    }
}
