package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.Tradeable;

/**
 * Represents a trade action between an actor (typically the player) and a trader.
 * This action allows an actor to exchange a tradeable item with a trader character
 * and receive corresponding benefits or items based on the trade.
 *
 * This class defines the interaction and provides the necessary details for executing
 * and describing the trade within the game's action system.
 *
 * @author Tan Yan Yi
 */
public class TradeAction extends Action {
    private final Actor trader;
    private final Tradeable tradeableItem;

    /**
     * Constructor for TradeAction.
     *
     * @param trader the {@link Actor} initiating or performing the trade
     * @param tradeableItem the {@link Tradeable} item being exchanged in the trade
     */
    public TradeAction(Actor trader, Tradeable tradeableItem) {
        this.trader = trader;
        this.tradeableItem = tradeableItem;
    }

    /**
     * Executes the trade action, allowing the actor to exchange the tradeable item
     * with the trader. The result of the trade is determined by the trade logic
     * within the item.
     *
     * @param actor the {@link Actor} performing the trade
     * @param map the {@link GameMap} where the trade is occurring
     * @return a descriptive string detailing the trade outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = tradeableItem.trade(actor, map);
        return result;
    }

    /**
     * Returns a description of this trade action for the menu display.
     *
     * @param actor the {@link Actor} who would perform this action
     * @return a string describing the trade action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " trades " + tradeableItem + " with " + trader;
    }
}
