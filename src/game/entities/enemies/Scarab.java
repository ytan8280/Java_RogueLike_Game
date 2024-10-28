package game.entities.enemies;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAction;
import game.actions.ExplodeAction;
import game.behaviours.WanderBehaviour;
import game.consumables.Consumable;
import game.effects.ScarabEffect;
import game.consumables.CrimsonTear;

/**
 * The Scarab class represents a non-aggressive enemy entity that carries valuable consumables.
 * Scarabs are creatures that wander around the map, and players can interact with them in two ways:
 * they can either consume the Scarab for temporary health and mana boosts or attack the Scarab,
 * causing it to explode and drop a valuable consumable, the Crimson Tear.
 *
 * @author: Rawad El Nemr
 */
public class Scarab extends Enemy implements Consumable {
    private static final int EXPLOSION_DAMAGE = 25;

    /**
     * Constructor for the Scarab.
     * Initializes the Scarab with a name, display character, hit points, and coins dropped.
     * Sets its default behavior to wander around the map.
     */
    public Scarab() {
        super("Scarab", 'b', 25, 15);
        this.behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Returns the list of allowable actions that another actor can perform on this Scarab.
     *
     * @param otherActor The actor performing the action.
     * @param direction  The direction of the other actor relative to this Scarab.
     * @param map        The current game map.
     * @return A list of allowable actions, including consumption of the Scarab.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        actions.add(new ConsumeAction(otherActor, this));
        return actions;
    }

    /**
     * Defines the consumption action for the Scarab.
     * When consumed, the Scarab is removed from the map, and the consuming actor gains
     * a temporary health and mana boost.
     *
     * @param actor The actor consuming the Scarab.
     * @param map   The current game map.
     * @return A string description of the consumption event.
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        this.unconscious(map);
        actor.addStatusEffect(new ScarabEffect());
        return "Scarab was eaten by " + actor + ". " + actor + " got a temporary health and mana boost.";
    }

    /**
     * Defines the unconsciousness behavior for the Scarab.
     * When the Scarab is defeated, it explodes, dealing damage to all surrounding actors,
     * and drops a Crimson Tear.
     *
     * @param actor The actor that caused the Scarab to become unconscious.
     * @param map   The current game map.
     * @return A string description of the unconscious event, including explosion damage and item drop.
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        String result = new ExplodeAction(EXPLOSION_DAMAGE).execute(this, map);

        Location actorLocation = map.locationOf(this);
        if (actorLocation != null)
        {
            actorLocation.addItem(new CrimsonTear());
        }

        return super.unconscious(actor, map) + ". \n" + this + " exploded and dealt "
                + EXPLOSION_DAMAGE + " damage to all surrounding actors. \n"
                + this + " dropped a Crimson Tear. " + result;
    }
}

