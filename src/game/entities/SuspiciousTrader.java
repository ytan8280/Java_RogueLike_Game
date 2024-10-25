package game.entities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.TradeAction;
import game.attributes.Ability;
import game.items.Tradeable;

public class SuspiciousTrader extends Actor {

    public SuspiciousTrader(){
        super("Suspicious Trader", 'ඞ', 100);
        this.addCapability(Ability.IMMORTAL);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_TRADE)) {
                actions.add(new TradeAction(this, (Tradeable) item));
            }
        }
        return actions;
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }
}
