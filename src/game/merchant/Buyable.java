package game.merchant;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Buyable {
    int getPrice();
    String buy(Actor actor, GameMap map);
}
