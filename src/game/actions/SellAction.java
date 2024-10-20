package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Sellable;

public class SellAction extends Action {
    private final Actor seller;
    private final Sellable sellable;

    public SellAction(Actor seller, Sellable sellable) {
        this.seller = seller;
        this.sellable = sellable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return sellable.sell(actor, seller, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + sellable;
    }
}
