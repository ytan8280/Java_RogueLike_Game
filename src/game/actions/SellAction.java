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
    public String execute(Actor buyer, GameMap map) {
        return sellable.sell(buyer, seller, map);
    }

    @Override
    public String menuDescription(Actor buyer) {
        return seller + " sells " + sellable + " to " + buyer;
    }
}
