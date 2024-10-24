package game.tradeables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface TradeableItem {
    String trade(Actor actor, GameMap map);
}