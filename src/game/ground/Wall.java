package game.ground;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * A class representing a wall that cannot be entered by any actor.
 * The Wall class extends the Ground class and overrides the canActorEnter method
 * to ensure that no actor can pass through or enter a wall. Walls are used as impassable barriers in
 * the game environment, represented by the character '#'.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by: Gurgobind Singh
 *
 */
public class Wall extends Ground
{

    /**
     * Constructor.
     *
     * Creates a Wall object that is represented by the character '#' and is labeled "Wall".
     * Walls are solid, impassable terrain that block movement and entry.
     */
    public Wall()
    {
        super('#', "Wall");
    }

    /**
     * Implement impassable terrain.
     * Ensures that no actor can enter or pass through the Wall.
     *
     * @param actor the Actor to check
     * @return false
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

}
