package game.ground;

import edu.monash.fit2099.engine.positions.Ground;
import game.attributes.Ability;

/**
 * A class that represents a random puddle of water.
 * The Puddle class extends the Ground class and adds the FIRE_RESISTANT capability.
 * This means that any ground represented by a puddle is resistant to fire-based effects and cannot catch fire.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh
 *
 */
public class Puddle extends Ground
{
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

}
