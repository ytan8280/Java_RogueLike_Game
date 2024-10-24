package game.powers;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.attributes.Status;

/**
 * The Frost class represents a divine power associated with freezing and ice-related effects.
 * This power can cause the target to drop all their items if they are near water, simulating the effect of frost
 * freezing their belongings and making them drop to the ground.
 *
 * @author: Gurgobind Singh
 */
public class Frost implements DivinePower {

    /**
     * Applies the Frost special attack, which forces the target to drop all their items if they are standing on
     * a location that has the "BODY_OF_WATER" capability. Otherwise, it has no major effect.
     *
     * @param actor the actor using the Frost power
     * @param target the target actor being affected by the frost
     * @param map the current game map, used to determine the target's location
     * @return a description of the special attack's outcome, detailing whether the target dropped their items
     */
    @Override
    public String applySpecialAttack(Actor actor, Actor target, GameMap map) {
        Location targetLocation = map.locationOf(target);
        ActionList dropActions = new ActionList();
        String result = "";

        // If the target is standing on water, force them to drop their items
        if (targetLocation.getGround().hasCapability(Status.BODY_OF_WATER)) {
            for (Item item : target.getItemInventory()) {
                dropActions.add(new DropAction(item));
            }

            // Execute all the drop actions, forcing the target to drop their items
            for (Action dropAction : dropActions) {
                dropAction.execute(target, map);
            }

            result += "The cold seizes the water beneath, and the ground betrays your footing.";
        } else {
            result += "The ground remains steadfast, providing solid footing as the chill of the frost fails to take hold.";
        }

        return result;
    }

    /**
     * Retrieves the name of the divine power, "Frost".
     *
     * @return the name of the divine power
     */
    @Override
    public String getName() {
        return "Frost";
    }

    /**
     * Transitions to the next divine power, which is Wind in this case.
     *
     * @param display the display used to notify the player of the power change
     * @param actor the actor transitioning to the next power
     * @return the next divine power, which is Wind
     */
    @Override
    public DivinePower nextPower(Display display, Actor actor) {
        DivinePower nextPower = new Wind();
        display.println(nextPower.toString());
        return nextPower;
    }

    /**
     * Returns a description of the Frost power, highlighting its chilling and freezing effects.
     *
     * @return a string representation of the Frost power
     */
    @Override
    public String toString() {
        return "The air turns bitter, and the land shudders beneath an ancient cold. Frost grips all in its chilling embrace.";
    }

}
