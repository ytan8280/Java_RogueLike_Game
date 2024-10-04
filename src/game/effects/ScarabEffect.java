package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * The ScarabEffect class represents a status effect that temporarily increases
 * both the health and mana of the affected actor for a limited duration.
 * The effect increases the maximum health and mana of the actor at the start of the effect
 * and decreases them when the effect expires.
 *
 * @author Rawad El Nemr
 *
 */
public class ScarabEffect extends StatusEffect {
    /**
     * The amount by which the actor's maximum health is increased when the effect is active.
     */
    private static final int HEALTH_BOOST = 30;

    /**
     * The amount by which the actor's maximum mana is increased when the effect is active.
     */
    private static final int MANA_BOOST = 50;

    /**
     * The number of turns the effect will last.
     */
    private static final int MAXIMUM_AGE = 10;

    /**
     * The current age of the ScarabEffect, decreases each turn until the effect expires.
     */
    private int age;

    /**
     * Constructor for the ScarabEffect status effect.
     * Initializes the effect with a fixed name ("Scarab Effect") and sets the
     * number of turns for which the effect will last.
     */
    public ScarabEffect() {
        super("Scarab Effect");
        this.age = MAXIMUM_AGE;
    }

    /**
     * Applies the Scarab effect to the actor at the start, increasing maximum health and mana.
     * As the effect ages, it will be removed after the set duration, decreasing the actor's maximum health and mana.
     *
     * @param location The current location of the actor.
     * @param actor The actor affected by the scarab effect.
     */
    @Override
    public void tick(Location location, Actor actor) {
        if (this.age == 0) {
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, HEALTH_BOOST);
            actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.DECREASE, MANA_BOOST);
            actor.removeStatusEffect(this);
            return;
        } else if (this.age == MAXIMUM_AGE) {
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALTH_BOOST);
            actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_BOOST);
        }
        this.age--;

        super.tick(location, actor);
    }
}
