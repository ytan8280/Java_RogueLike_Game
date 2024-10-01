package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import game.attributes.Ability;

/**
 * A class that represents the floor inside a building.
 * The Floor class extends the Ground class and overrides its behaviour to restrict access.
 * Only actors that have the ENTER_FLOOR capability are allowed to move onto a Floor tile.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by: Gurgobind Singh
 */
public class Floor extends Ground
{
    /**
     * Constructor.
     *
     * Creates a Floor object with a display character and a description.
     * The Floor is represented by the character '_' on the map.
     */
    public Floor() {
        super('_', "Floor");
    }

    /**
     * Implement a terrain that is only passable if actor has ENTER_GROUND capability.
     *
     * @param actor the Actor to check
     * @return true or false
     */
    @Override
    public boolean canActorEnter(Actor actor)
    {
        return actor.hasCapability(Ability.ENTER_GROUND);
    }

}
