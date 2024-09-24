package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

public class ScarabEffect extends StatusEffect {
    private static final int HEALTH_BOOST = 30;
    private static final int MANA_BOOST = 50;
    private static final int MAXIMUM_AGE = 10;
    private int age;

    public ScarabEffect() {
        super("Scarab Effect");
        this.age = MAXIMUM_AGE;
    }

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
