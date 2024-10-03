package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actions.EnterGateAction;
import game.attributes.Ability;
import game.utility.Destination;
import game.utility.FancyMessage;

import java.util.List;
import java.util.Map;

/**
 * Represents a gate in the game that allows actors to travel between different maps.
 * A gate provides an action to enter it and move to a specified destination.
 * Created by:
 * @author Tan Yan Yi
 */
public class Gate extends Ground {
    /**
     * A map of destination GameMaps and their corresponding Locations.
     * This defines where the gate will transport the actor.
     */
    private List<Destination> destinations; // Map of destinations

    /**
     * Constructor for the generic Gate class.
     *
     * @param destinations    A map of destination GameMaps and their corresponding Locations
     */
    public Gate(List<Destination> destinations)
    {
        super('H', "Gate");
        this.destinations = destinations;
    }

    /**
     * Returns the list of allowable actions for an actor when near the gate.
     * The available actions depend on the gate's destination maps and locations.
     * Each destination has a corresponding action to travel there, along with a fancy message.
     *
     * @param actor     The actor interacting with the gate
     * @param location  The location of the gate
     * @param direction The direction from the actor to the gate
     * @return A list of actions that the actor can perform (e.g., enter the gate)
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction)
    {
        ActionList actions = new ActionList();
        for (Destination destination : destinations) {
            // Add EnterGateAction and specify the fancy message for the destination
            actions.add(new EnterGateAction(destination));
        }
        return actions;
    }
}
