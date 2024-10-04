package game.consumables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.effects.Regeneration;

/**
 * Class representing the Crimson Tear, a consumable item that grants the actor
 * the Regeneration status effect upon consumption.
 * The Crimson Tear is designed to provide a healing effect by applying the
 * Regeneration status effect to the actor who consumes it.
 * This item is intended to be used by actors during gameplay to regain health over time.
 * It can be consumed by any actor to receive the regenerative benefits
 *
 * @author: Rawad El Nemr
 */
 public class CrimsonTear extends ConsumableItem {

    /**
     * Constructor for Crimson Tear.
     * Initializes the Crimson Tear with its name, display character, and sets it to be portable.
     */
    public CrimsonTear() {
        super("Crimson Tear", '*', true);
    }

    /**
     * Defines the behavior when an actor consumes the Crimson Tear.
     * The actor is granted the Regeneration status effect, allowing them to recover health over time.
     *
     * @param actor the actor consuming the item
     * @param map the game map where the consumption takes place
     * @return a string describing the result of the consumption
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.addStatusEffect(new Regeneration());
        actor.removeItemFromInventory(this);
        return actor + "consumes " + this + " giving them the Regeneration status effect.";
    }
}
