package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Action that allows an Actor to enter a gate and move to a different map and location.
 * It displays a fancy message when the gate is entered and performs a check to ensure the destination is not blocked.
 * @author Tan Yan Yi
 */
public class EnterGateAction extends Action {
    private GameMap destinationMap;
    private Location destinationLocation;
    private String fancyMessage;

    /**
     * Constructor for EnterGateAction.
     *
     * @param destinationMap     The GameMap to which the actor will move
     * @param destinationLocation The Location on the destination map
     * @param fancyMessage       The fancy message to display when entering the gate
     */
    public EnterGateAction(GameMap destinationMap, Location destinationLocation, String fancyMessage) {
        this.destinationMap = destinationMap;
        this.destinationLocation = destinationLocation;
        this.fancyMessage = fancyMessage;
    }

    /**
     * Displays the fancy message with a visual delay for added effect.
     *
     * @param message The fancy message to display
     */
    private void displayFancyMessage(String message) {
        for (String line : message.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(30); // Delay for visual effect
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Executes the action of entering the gate.
     * Checks if the destination is blocked by another actor and, if not, moves the actor to the destination.
     * A fancy message is displayed before the move.
     *
     * @param actor The actor performing the action
     * @param map   The current GameMap the actor is on
     * @return A string describing the result of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // Check if the destination is blocked by another actor
        if (destinationLocation.containsAnActor()) {
            return actor + " cannot travel to " + destinationMap.toString() + " because the gate is blocked by " + destinationLocation.getActor();
        }
        // Display the fancy message when entering the location
        displayFancyMessage(fancyMessage);

        // Move the actor to the new location
        destinationMap.moveActor(actor, destinationLocation);
        return actor + " enters the gate and arrives at " + destinationMap.toString();
    }

    /**
     * Returns a description of the action for the menu.
     *
     * @param actor The actor performing the action
     * @return A string for the menu description
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " travels to " + destinationMap.toString();
    }


}
