package game.powers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

public interface DivinePower {
    String applySpecialAttack(Actor actor, Actor target, GameMap map);
    DivinePower nextPower(Display display, Actor actor);  // Defines the transition to the next divine power
    String getName();
}

