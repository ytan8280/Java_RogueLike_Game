package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * The Regeneration class represents a status effect that heals an actor over time.
 * The actor receives a health boost each turn for a limited number of turns.
 * After the maximum number of turns (age) has been reached, the effect is removed.
 *
 * @author Rawad El Nemr
 *
 */
public class Regeneration extends StatusEffect {
    /**
     * The amount of health restored to the actor per tick.
     */
    private static final int HEALTH_BOOST = 30;

    /**
     * The maximum number of ticks this effect will last.
     */
    private static final int MAXIMUM_AGE = 5;

    /**
     * The current age of the regeneration effect, decreases each tick until it reaches 0.
     */
    private int age;

    /**
     * Constructor for the Regeneration status effect.
     * Initializes the effect with a fixed name ("Regeneration") and sets the
     * number of turns for which the effect will last.
     */
    public Regeneration() {
        super("Regeneration");
        this.age = MAXIMUM_AGE;
    }

    /**
     * Updates the state of the Regeneration effect on the actor each turn.
     * This method is called every tick to heal the actor and decrease the remaining age of the effect.
     * If the effect's age reaches 0, the effect is removed from the actor.
     *
     * @param location the current location of the actor
     * @param actor the actor affected by the regeneration effect
     */
    @Override
    public void tick(Location location, Actor actor) {
        if (this.age == 0) {
            actor.removeStatusEffect(this);
            return;
        }
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALTH_BOOST);
        this.age--;

        super.tick(location, actor);
    }
}
