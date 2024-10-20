package game.merchant;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Sellable {
    int getSellPrice();
    String sell(Actor buyer, Actor seller, GameMap map);
}
