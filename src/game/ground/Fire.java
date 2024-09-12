package game.ground;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.attributes.Ability;

/**
 * A class representing fire that temporarily burns on top of the original ground.
 * The fire damages actors over time unless they are fire-resistant, and the fire
 * eventually reverts to the original ground after the burn duration ends.
 *
 * @author Gurgobind Singh
 */
public class Fire extends Ground
{
    /**
     * The original duration of the fire's burn. This value remains constant and is used to reset the burnDuration.
     */
    private final int BURN_DURATION;

    /**
     * The original ground before the fire was created, which will be restored once the fire burns out.
     */
    private Ground originalGround;

    /**
     * The actor responsible for starting the fire.
     */
    private Actor perpetrator;

    /**
     * The map on which the victim actor is located.
     */
    private GameMap map;

    /**
     * The remaining number of turns the fire will burn. This value decreases every turn.
     */
    private int burnDuration;

    /**
     * The amount of fire damage that will be inflicted on any actor standing on the fire.
     */
    private int fireDamage;

    /**
     * Constructor for the Fire class.
     * Creates a Fire object that is represented by the character 'w' and is labeled "Fire".
     *
     * @param originalGround the original ground that will be restored after the fire burns out
     * @param burnDuration the number of turns the fire will last
     * @param fireDamage the amount of damage dealt to actors standing on the fire
     * @param perpetrator the actor responsible for starting the fire
     * @param map the game map where the victim actor is located
     */
    public Fire(Ground originalGround, int burnDuration, int fireDamage, Actor perpetrator, GameMap map)
    {
        super('w', "Fire");
        this.originalGround = originalGround;
        this.burnDuration = burnDuration;
        this.fireDamage = fireDamage;
        this.perpetrator = perpetrator;
        this.map = map;
        this.BURN_DURATION = burnDuration;
    }

    /**
     * Applies fire damage to an actor standing on fire. The actor takes damage unless they are fire-resistant,
     * and if the actor becomes unconscious due to the damage, the unconscious method is called with the perpetrator and map.
     *
     * @param actor the actor to apply damage to
     * @param fireDamage the amount of fire damage to apply
     * @return a message describing the fire damage dealt and whether the actor becomes unconscious
     */
    public String applyFireDamage(Actor actor, int fireDamage)
    {
        String result = "";

        actor.hurt(fireDamage);
        result += actor + " takes fire damage.";

        if (!actor.isConscious())
        {
            result += "\n"+ actor.unconscious(perpetrator, map);
        }

        return result;
    }

    /**
     * This method is called each turn to handle the burning logic of the fire.
     * It applies fire damage to any actor standing on the fire, unless they have fire resistance.
     * When the burn duration ends, the ground reverts to its original state.
     *
     * @param location the location of the fire on the map
     */
    @Override
    public void tick(Location location)
    {
        super.tick(location);

        Display display = new Display();

        Actor actor = location.getActor();

        if (actor != null && burnDuration < BURN_DURATION && burnDuration != 0 && !actor.hasCapability(Ability.FIRE_RESISTANT))
        {
            display.println(applyFireDamage(actor, fireDamage)); // Apply fire damage to actor
        }

        if (burnDuration <= 0)
        {
            location.setGround(originalGround);
        }

        burnDuration --;
    }

    /**
     * Determines if an actor can enter the fire tile. The original ground's properties
     * dictate whether the actor can pass through the fire.
     *
     * @param actor the actor to check
     * @return true if the original ground allows actor entry, false otherwise
     */
    @Override
    public boolean canActorEnter(Actor actor)
    {
        return originalGround.canActorEnter(actor);
    }

}
