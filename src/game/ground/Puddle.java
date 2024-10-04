package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAction;
import game.attributes.Ability;
import game.consumables.Consumable;
import game.entities.enemies.Scarab;

import java.util.Random;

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
    private static final int SCARAB_SPAWN_CHANCE = 10;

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
        if (location.getActor() == actor) {
            actions.add(new ConsumeAction(actor, this));
        }
        return actions;
    }

    @Override
    public String consume(Actor actor, GameMap map) {
        actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_BOOST);
        String result = actor + " drinks from a puddle. They gain " + MANA_BOOST + " mana.";

        if (new Random().nextInt(0, 100) < SCARAB_SPAWN_CHANCE) {
            Location here = map.locationOf(actor);
            Scarab scarab = new Scarab();
            for (Exit exit : here.getExits()) {
                Location there = exit.getDestination();
                if (!map.isAnActorAt(there) && there.getGround().canActorEnter(scarab)) {
                    map.addActor(scarab, there);
                    result += " A scarab has spawned.";
                    break;
                }
            }
        }

        return result;
    }
}
