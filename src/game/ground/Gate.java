package game.ground;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actions.EnterGateAction;
import game.attributes.Ability;
import game.utility.FancyMessage;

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
    private Map<GameMap, Location> destinations; // Map of destinations

    /**
     * Constructor for the generic Gate class.
     *
     * @param destinations    A map of destination GameMaps and their corresponding Locations
     */
    public Gate(Map<GameMap, Location> destinations)
    {
        super('H', "Gate");
        this.destinations = destinations;
    }

    /**
     * Get the fancy message for the corresponding GameMap.
     *
     * @param map The GameMap to retrieve the fancy message for
     * @return The corresponding fancy message
     */
    private String getFancyMessage(GameMap map) {
        if (map.toString().equals("Gravesite Plain") /* reference to your Gravesite map */) {
            return FancyMessage.GRAVESITE_PLAIN;
        } else if (map.toString().equals("Belurat, Tower Settlement") /* reference to your Tower Settlement map */) {
            return FancyMessage.BELURAT_TOWER_SETTLEMENT;
        } else if (map.toString().equals("Belurat Sewers") /* reference to your Sewers map */) {
            return FancyMessage.BELURAT_SEWERS;
        }
        return ""; // Default if no match found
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
        for (Map.Entry<GameMap, Location> entry : destinations.entrySet()) {
            // Add EnterGateAction and specify the fancy message for the destination
            actions.add(new EnterGateAction(entry.getKey(), entry.getValue(), getFancyMessage(entry.getKey())));
        }
        return actions;
    }
}
