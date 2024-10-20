package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Sellable;

public class SellAction extends Action {
    private final Actor buyer;
    private final Sellable sellable;

    public SellAction(Actor buyer, Sellable sellable) {
        this.buyer = buyer;
        this.sellable = sellable;
    }

    @Override
    public String execute(Actor seller, GameMap map) {
        return sellable.sell(buyer, seller, map);
    }

    @Override
    public String menuDescription(Actor seller) {
        return seller + " sells " + sellable + " to " + buyer + " for " + sellable.getSellPrice();
    }
}
