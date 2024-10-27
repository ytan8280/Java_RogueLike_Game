package game.entities.enemies;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;
import game.behaviours.FollowBehaviour;
import game.behaviours.StompBehaviour;
import game.behaviours.WanderBehaviour;
import game.attributes.Status;

/**
 * Class representing the Furnace Golem, a powerful enemy entity that can wander around the map,
 * follow and stomp hostile actors. The Furnace Golem is resistant to fire attacks and has a large pool of hit points.
 * The Golem's behaviour is dynamic, allowing it to adapt to the presence of enemies by switching from wandering
 * to attacking or following its target.
 * Extends the abstract Enemy class.
 *
 * Created by Adrian Kristanto
 * Modified by Gurgobind Singh
 */
public class FurnaceGolem extends Enemy {
    /**
     * Constructor.
     *
     * Initializes the Furnace Golem with a name, display character, hit points, and coins dropped.
     * The Golem starts with the FIRE_RESISTANT ability and a default behaviour of wandering the map.
     */
    public FurnaceGolem() {
        super("Furnace Golem", 'A', 1000, 100);
        this.addCapability(Ability.FIRE_RESISTANT);
        this.addBehaviour(999, new WanderBehaviour());
    }

    /**
     * Overrides the allowableActions method to add follow and stomp behaviours when
     * a hostile actor interacts with the Golem.
     *
     * @param otherActor the actor interacting with the Golem
     * @param direction the direction of the other actor relative to the Golem
     * @param map the current GameMap
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            this.addBehaviour(997, new StompBehaviour(otherActor));
            this.addBehaviour(998, new FollowBehaviour(otherActor));
        }

        return actions;
    }
}
