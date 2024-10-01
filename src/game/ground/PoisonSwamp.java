package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.attributes.Ability;
import game.effects.PoisonEffect;

/**
 * A class that represents a Poison Swamp.
 * The PoisonSwamp class extends the Ground class and provides a terrain that poisons actors standing on it.
 * Created by:
 * @author Tan Yan Yi
 *
 */
public class PoisonSwamp extends Ground {
    private static final int POISON_DURATION = 3;
    private static final int POISON_DAMAGE = 5;

    /**
     * Constructor.
     *
     * Creates a PoisonSwamp object that is represented by the character '+' and is labeled "PoisonSwamp".
     */
    public PoisonSwamp() {
        super('+', "PoisonSwamp");
    }

    /**
     * Applies poison damage to the actor standing on the PoisonSwamp.
     *
     * @param actor the actor standing on the PoisonSwamp
     * @return a result message indicating the actor has taken poison damage
     */
    public String applyPoisonDamage(Actor actor)
    {
        String result = "";

        actor.addStatusEffect(new PoisonEffect(POISON_DAMAGE, POISON_DURATION, null));
        result += actor + " takes poison damage.";

        return result;
    }

    /**
     * This method is called each turn to handle the poison effect of the swamp.
     * It applies poison damage to any actor standing on the PoisonSwamp, unless they have poison resistance.
     *
     * @param location the location of the PoisonSwamp on the map
     */
    @Override
    public void tick(Location location)
    {
        Actor actor = location.getActor();

        if (actor != null && actor.isConscious() && !actor.hasCapability(Ability.POISON_RESISTANT))
        {
            applyPoisonDamage(actor);
        }

    }

}
