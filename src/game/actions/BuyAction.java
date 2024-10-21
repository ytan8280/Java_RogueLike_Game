package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Buyable;
import game.merchant.Trader;

public class BuyAction extends Action {
    private final Trader seller;
    private final Buyable buyable;

    public BuyAction(Trader seller, Buyable buyable) {
        this.seller = seller;
        this.buyable = buyable;
    }

    @Override
    public String execute(Actor buyer, GameMap map) {
        return buyable.buy(buyer, seller, map);
    }

    @Override
    public String menuDescription(Actor buyer) {
        return buyer + " buys " + buyable + " from " + seller + " for " + buyable.getBuyPrice();
    }
}
