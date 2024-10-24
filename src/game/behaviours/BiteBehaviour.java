package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.powers.DivinePower;
import game.powers.DivinePowerManager;

import java.util.Random;

public class BiteBehaviour extends Action implements Behaviour
{
    /**
     * The target of the bite attack.
     */
    private final Actor TARGET;
    private final DivinePowerManager divinePowerManager;

    private static final  int BITE_CHANCE = 30;

    private static final int BITE_DAMAGE = 15;

    private static final int POWER_CHANGE_CHANCE = 25;

    private static final int BOUNDARY = 100;
    private final Random RANDOM = new Random();

    public BiteBehaviour(Actor target, DivinePowerManager divinePowerManager)
    {
        this.TARGET = target;
        this.divinePowerManager = divinePowerManager;
    }

    /**
     * Determines if an event occurs based on a given chance.
     *
     * @param chance The chance (in percentage) for the event to occur.
     * @return true if the event occurs, false otherwise.
     */
    private boolean happens(int chance) {
        return RANDOM.nextInt(BOUNDARY) < chance; // Returns true if the random number is less than the chance.
    }

    @Override
    public String execute(Actor actor, GameMap map){
        String result = "";
        Display display = new Display();

        if (happens(POWER_CHANGE_CHANCE)){
            DivinePower newPower = divinePowerManager.getCurrentDivinePower().nextPower(display, actor);
            divinePowerManager.setCurrentDivinePower(newPower);  // Update the current divine power
        }

        String specialAttackResult = divinePowerManager.getCurrentDivinePower().applySpecialAttack(actor, TARGET, map);
        result += specialAttackResult + "\n";

        if (happens(BITE_CHANCE))
        {
            TARGET.hurt(BITE_DAMAGE);
            result += actor + " chomps " + TARGET + " for " + BITE_DAMAGE + " damage ";
        }else {
            result += actor + " misses " + TARGET;
        }

        if (!TARGET.isConscious()) {
            result += "\n" + TARGET.unconscious(actor, map);
        }

        return result;
    }

    /**
     * Returns the Action associated with this behaviour if the target is adjacent to the actor.
     * If the target is not adjacent, this method returns null.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the map where the actor is located
     * @return this Action if the target is adjacent, or null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (map.locationOf(actor).getExits().stream().anyMatch(exit -> exit.getDestination() == map.locationOf(TARGET))) {
            return this;
        }
        return null;
    }

    @Override
    public String menuDescription(Actor actor) {
        return "";
    }

}
