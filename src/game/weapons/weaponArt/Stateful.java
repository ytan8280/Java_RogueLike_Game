package game.weapons.weaponArt;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Stateful {
    String saveState(Actor target, GameMap map);
    String restoreState(Actor target, GameMap map);
}

