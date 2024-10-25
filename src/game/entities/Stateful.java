package game.entities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Stateful {
    String saveState(Actor attacker, Actor target, GameMap map);
    String restoreState(Actor attacker, Actor target, GameMap map);
}

