package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAction;
import game.attributes.Ability;
import game.consumerables.Consumable;

/**
 * A class that represents a random puddle of water.
 * The Puddle class extends the Ground class and adds the FIRE_RESISTANT capability.
 * This means that any ground represented by a puddle is resistant to fire-based effects and cannot catch fire.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh
 *
 */
public class Puddle extends Ground implements Consumable
{
    private static final int MANA_BOOST = 5;

    /**
     * Constructor.
     *
     * Creates a Puddle object with a display character and description.
     * The puddle is represented by the character '~' on the map and automatically
     * gains the FIRE_RESISTANT capability to prevent it from being affected by fire.
     */
    public Puddle()
    {
        super('~', "Puddle");
        this.addCapability(Ability.FIRE_RESISTANT);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);
        actions.add(new ConsumeAction(actor, this));
        return actions;
    }

    @Override
    public String consume(Actor actor, GameMap map) {
        actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_BOOST);
        return actor + " drinks from a puddle. They gain " + MANA_BOOST + " mana.";
    }
}
