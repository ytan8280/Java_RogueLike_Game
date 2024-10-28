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

/**
 * Represents a Merchant that can sell items to Actors.
 */
public class Merchant extends Actor implements Trader {
    private final List<Buyable> shop = new ArrayList<>();

    /**
     * Constructor for the Merchant.
     */
    public Merchant() {
        super("Merchant", 'M', 200);
        this.addCapability(Ability.IMMORTAL);
        this.addCapability(Ability.CAN_BE_SOLD_TO);
    }

    /**
     * Defines the Merchant's behavior during their turn.
     * In this implementation, the Merchant does nothing.
     *
     * @param actions the list of actions available to the Merchant
     * @param lastAction the last action taken by the Merchant
     * @param map the GameMap the Merchant is on
     * @param display the Display for showing output
     * @return an action representing the Merchant's turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }

    /**
     * Determines the allowable actions for another Actor interacting with the Merchant.
     * If the Actor can buy and has enough balance, the Merchant will offer items for sale.
     *
     * @param otherActor the Actor interacting with the Merchant
     * @param direction the direction of interaction
     * @param map the GameMap where the interaction occurs
     * @return a list of actions that the Actor can perform
     */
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

    /**
     * Adds a Buyable item to the Merchant's shop.
     *
     * @param buyable the item to add to the shop
     */
    @Override
    public void addToShop(Buyable buyable) {
        shop.add(buyable);
    }

    /**
     * Removes a Buyable item from the Merchant's shop.
     *
     * @param buyable the item to remove from the shop
     */
    @Override
    public void removeFromShop(Buyable buyable) {
        shop.remove(buyable);
    }
}
