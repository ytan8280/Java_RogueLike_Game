package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.Tradeable;

public class TradeAction extends Action {
    private final Actor trader;
    private final Tradeable tradeableItem;

    public TradeAction(Actor trader, Tradeable tradeableItem) {
        this.trader = trader;
        this.tradeableItem = tradeableItem;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        String result = "";
        result += tradeableItem.trade(actor, map);
        return result;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " trades " + tradeableItem + " with " + trader;
    }
}
