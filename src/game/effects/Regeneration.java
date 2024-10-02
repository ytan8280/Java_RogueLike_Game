package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

public class Regeneration extends StatusEffect {
    private static final int HEALTH_BOOST = 30;
    private static final int MAXIMUM_AGE = 5;
    private int age;

    public Regeneration() {
        super("Regeneration");
        this.age = MAXIMUM_AGE;
    }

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
