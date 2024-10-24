package game.powers;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

public class Wind implements DivinePower{
    private final Random RANDOM = new Random();

    private static final int BOUNDARY = 100;
    private static final int FROST_CHANCE = 30;

    @Override
    public String applySpecialAttack(Actor actor, Actor target, GameMap map) {
        Location currentLocation = map.locationOf(actor);
        ArrayList<Action> moveActions = new ArrayList<>();

        for (Exit exit : currentLocation.getExits())
        {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(target))
            {
                moveActions.add(destination.getMoveAction(target, destination.toString() , exit.getHotKey()));
            }

        }

        if (!moveActions.isEmpty())
        {
            Action moveAction = moveActions.get(RANDOM.nextInt(moveActions.size()));
            moveAction.execute(target, map);
        }
        return ("The winds howl and rage, lifting you like a leaf in the storm.");
    }

    @Override
    public String getName()
    {
        return "Wind";
    }

    @Override
    public DivinePower nextPower(Display display, Actor actor)
    {
        DivinePower nextPower;
        if (new Random().nextInt(BOUNDARY) < FROST_CHANCE)
        {
             nextPower = new Frost();
        } else {
            nextPower = new Lightning();
        }

        display.println(nextPower.toString());
        return nextPower;
    }

    @Override
    public String toString() {
        return "The winds howl like a forgotten storm, swirling with untamed power. The sky shifts, and the tempest awakens.";
    }

}
