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

public class Frost implements DivinePower
{

    @Override
    public String applySpecialAttack(Actor actor, Actor target, GameMap map) {
        Location targetLocation = map.locationOf(target);
        ActionList dropActions = new ActionList();
        String result = "";

        if (targetLocation.getGround().hasCapability(Status.BODY_OF_WATER))
        {

            for (Item item : target.getItemInventory())
            {
                dropActions.add(new DropAction(item));
            }
            // Perform the drop actions
            for (Action dropAction : dropActions)
            {
                dropAction.execute(target, map);
            }

            result += "The cold seizes the water beneath, and the ground betrays your footing.";
        }else{
            result += "The ground remains steadfast, providing solid footing as the chill of the frost fails to take hold.";
        }

        return result;
    }

    @Override
    public String getName()
    {
        return "Frost";
    }

    @Override
    public DivinePower nextPower(Display display, Actor actor)
    {
        DivinePower nextPower = new Wind();
        display.println(nextPower.toString());
        return nextPower;
    }

    @Override
    public String toString() {
        return "The air turns bitter, and the land shudders beneath an ancient cold. Frost grips all in its chilling embrace.";
    }

}