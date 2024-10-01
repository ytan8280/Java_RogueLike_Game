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
    private int poisonDamage;

    /**
     * The duration of the poison in terms of the number of turns it will last.
     */
    private int poisonDuration;

    /**
     * The actor who applied the poison, if applicable.
     */
    private Actor perpetrator;

    /**
     * Constructor to create a PoisonEffect.
     *
     * @param poisonDamage   The amount of damage dealt by the poison each turn
     * @param poisonDuration The duration (in turns) for which the poison will last
     * @param perpetrator    The actor responsible for applying the poison (can be null)
     */
    public PoisonEffect(int poisonDamage, int poisonDuration, Actor perpetrator) {
        super("Poisoned");
        this.poisonDamage = poisonDamage;
        this.poisonDuration = poisonDuration;
        this.perpetrator = perpetrator;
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

