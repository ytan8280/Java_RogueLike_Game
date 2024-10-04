package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents a poison status effect that damages an actor over time.
 * The effect deals damage each turn and can eventually kill the affected actor.
 * Created by:
 * @author Tan Yan Yi
 */
public class PoisonEffect extends StatusEffect {

    /**
     * The amount of damage inflicted by the poison each turn.
     */
    private final int POISON_DAMAGE;

    /**
     * The duration of the poison in terms of the number of turns it will last.
     */
    private int poisonDuration;

    /**
     * The actor who applied the poison, if applicable.
     */
    private final Actor PERPETRATOR;

    /**
     * Constructor to create a PoisonEffect.
     *
     * @param poisonDamage   The amount of damage dealt by the poison each turn
     * @param poisonDuration The duration (in turns) for which the poison will last
     * @param perpetrator    The actor responsible for applying the poison (can be null)
     */
    public PoisonEffect(int poisonDamage, int poisonDuration, Actor perpetrator) {
        super("Poisoned");
        this.POISON_DAMAGE = poisonDamage;
        this.poisonDuration = poisonDuration;
        this.PERPETRATOR = perpetrator;
    }

    /**
     * Applies the poison effect each turn. The poisoned actor takes damage, and the duration decreases by one turn.
     * If the actor dies due to poison, they are marked as unconscious.
     *
     * @param location The current location of the actor
     * @param actor    The actor affected by the poison
     */
    @Override
    public void tick(Location location, Actor actor) {
        Display display = new Display();

        if (actor.isConscious() && poisonDuration > 0) {
            actor.hurt(POISON_DAMAGE);
            poisonDuration--;
            display.println(actor + " is Poisoned.");
        }

        // Remove the poison effect if the duration has expired
        if (poisonDuration == 0) {
            actor.removeStatusEffect(this);  // Remove poison effect after it ends
            display.println(actor + " is no longer Poisoned.");
        }

        // If the actor dies due to poison, handle their death
        if (!actor.isConscious()) {
            display.println(actor + " died due to Poison Effect.");

            if (location != null) {
                GameMap map = location.map();
                // If there's a perpetrator, pass them to the unconscious method
                if (PERPETRATOR != null) {
                    display.println(actor.unconscious(PERPETRATOR, map));
                } else {
                    // If no perpetrator, call the method without a perpetrator
                    display.println(actor.unconscious(map));
                }
            }
        }
    }

    /**
     * Provides a string representation of the poison effect, including the remaining duration.
     *
     * @return A string describing the poison effect and how many turns are left
     */
    @Override
    public String toString() {
        return super.toString() + " (" + poisonDuration + " turns remaining)";
    }
}

