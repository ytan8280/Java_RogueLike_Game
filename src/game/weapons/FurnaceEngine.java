package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.behaviours.StompBehaviour;
import game.weapons.weaponArt.WeaponArt;

public class FurnaceEngine extends WeaponItem {

    // Constructor
    public FurnaceEngine(WeaponArt weaponArt) {
        super("Furnace Engine", 'E', 100, "stomps", 5, weaponArt);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        // Create a StompBehaviour instance with the target
        StompBehaviour stompBehaviour = new StompBehaviour(target);

        // Execute the stomp action
        String result = stompBehaviour.execute(attacker, map);

        // Return the result from the stomp action
        return result;
    }
}
