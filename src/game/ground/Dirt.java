package game.ground;

import edu.monash.fit2099.engine.positions.Ground;

/**
 * A class that represents bare dirt.
 * The Dirt class extends the Ground class and provides a simple terrain type represented by the character '.'
 * and labeled as "Dirt". It acts as passable terrain for actors, forming the basic walkable areas in the game environment.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by: Gurgobind Singh
 *
 */
public class Dirt extends Ground
{
    /**
     * Constructor.
     *
     * Creates a Dirt object that is represented by the character '.' and is labeled "Dirt".
     * Dirt is a basic ground type that allows actors to walk on it freely.
     */
    public Dirt()
    {
        super('.', "Dirt");
    }

}