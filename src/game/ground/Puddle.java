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
import game.attributes.Status;
import game.consumables.Consumable;
import game.entities.enemies.Scarab;

import java.util.Random;

/**
 * Represents a puddle of water on the ground in the game.
 * The Puddle class extends the Ground class and is marked with the Ability FIRE_RESISTANT
 * capability, meaning that it cannot catch fire. When an actor stands on a puddle, they can consume it to
 * gain a mana boost, and there is a chance of spawning a Scarab nearby.
 *
 * Created by: Adrian Kristanto
 * Modified by: Gurgobind Singh
 */
public class Puddle extends Ground implements Consumable {

    /**
     * The amount of mana the actor gains when consuming from the puddle.
     */
    private static final int MANA_BOOST = 5;

    /**
     * The percentage chance (out of 100) for a scarab to spawn when an actor drinks from the puddle.
     */
    private static final int SCARAB_SPAWN_CHANCE = 10;

    /**
     * Constructor for the Puddle class.
     *
     * Initializes the puddle to be represented by the '~' character on the map.
     * Adds the Ability FIRE_RESISTANT and Status BODY_OF_WATER capability, making the puddle immune to fire effects.
     */
    public Puddle() {
        super('~', "Puddle");
        this.addCapability(Ability.FIRE_RESISTANT);
        this.addCapability(Status.BODY_OF_WATER);
    }

    /**
     * Returns the allowable actions that an actor can perform when interacting with this puddle.
     *
     * If the actor is standing on the puddle, they are allowed to consume the puddle to gain mana.
     *
     * @param actor     The actor interacting with the puddle.
     * @param location  The location of the puddle on the game map.
     * @param direction The direction of the actor relative to the puddle.
     * @return A list of actions the actor can perform, including consuming the puddle.
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = super.allowableActions(actor, location, direction);
        if (location.getActor() == actor) {
            actions.add(new ConsumeAction(actor, this));
        }
        return actions;
    }

    /**
     * Defines the behavior when the puddle is consumed by an actor.
     *
     * The actor gains a mana boost by drinking from the puddle, and there is a 10% chance of a scarab
     * spawning nearby on an adjacent tile.
     *
     * @param actor The actor consuming the puddle.
     * @param map   The game map where the puddle is located.
     * @return A string describing the outcome of the consumption, including mana gain and possible scarab spawn.
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MANA_BOOST);
        String result = actor + " drinks from a puddle. They gain " + MANA_BOOST + " mana.";

        // Attempt to spawn a Scarab with a 10% chance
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

