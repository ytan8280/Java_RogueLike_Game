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
}
