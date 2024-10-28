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
import game.items.TradeableItem;
import game.items.TradeableItemRegistry;

/**
 * Represents the Suspicious Trader character in the game, a unique NPC who offers trading options for
 * players carrying certain tradeable items.
 * The Suspicious Trader is immortal and can only perform trades; they will not take other actions
 * during the game.
 *
 * When a player interacts with the Suspicious Trader, the available trade actions depend on the items
 * the player carries that match registered items in the TradeableItemRegistry.
 *
 * @author Tan Yan Yi
 *
 */
public class SuspiciousTrader extends Actor {

    /**
     * Constructor for SuspiciousTrader.
     * Initializes the character with a specific name, display character, and sets their health.
     * The Suspicious Trader is also granted the "IMMORTAL" ability.
     */
    public SuspiciousTrader(){
        super("Suspicious Trader", 'ඞ', 100);
        this.addCapability(Ability.IMMORTAL);
    }

    /**
     * Returns an ActionList of trade actions for the items in the other actor's inventory
     * that can be traded with the Suspicious Trader.
     *
     * @param otherActor the {@link Actor} interacting with the Suspicious Trader
     * @param direction the direction from which the other actor is approaching
     * @param map the {@link GameMap} where the interaction occurs
     * @return an ActionList containing available trade actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();

        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_TRADE)) {
                TradeableItem tradeableItem = TradeableItemRegistry.getTradeableItemById(item.toString());
                if (tradeableItem != null) {
                    actions.add(new TradeAction(this, tradeableItem));
                }
            }
        }
        return actions;
    }

    /**
     * Defines the actions the Suspicious Trader takes on their turn.
     * The Suspicious Trader performs no action by default, as they are solely an interactive NPC.
     *
     * @param actions the list of possible actions
     * @param lastAction the last action performed
     * @param map the current {@link GameMap}
     * @param display the display to use for showing messages
     * @return a DoNothingAction, as the Suspicious Trader does not engage actively in the game
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }
}
