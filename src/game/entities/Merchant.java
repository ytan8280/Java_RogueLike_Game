package game.entities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.BuyAction;
import game.attributes.Ability;
import game.merchant.Buyable;
import game.merchant.Trader;

import java.util.ArrayList;
import java.util.List;

public class Merchant extends Actor implements Trader {
    private final List<Buyable> shop = new ArrayList<>();

    public Merchant() {
        super("Merchant", 'M', 200);
        this.addCapability(Ability.CAN_BE_SOLD_TO);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        if (otherActor.hasCapability(Ability.CAN_BUY)) {
            for (Buyable buyable : shop) {
                if (otherActor.getBalance() >= buyable.getBuyPrice()) {
                    actions.add(new BuyAction(this, buyable));
                }
            }
        }
        return actions;
    }

    @Override
    public void addToShop(Buyable buyable) {
        shop.add(buyable);
    }

    @Override
    public void removeFromShop(Buyable buyable) {
        shop.remove(buyable);
    }
}
