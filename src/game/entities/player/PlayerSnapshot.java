package game.entities.player;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;
import game.entities.Stateful;

import java.util.LinkedList;

/**
 * PlayerSnapshot is an implementation of the Stateful interface
 * that handles saving and restoring the state of a player character in the game.
 * It maintains a history of player states using a stack, allowing for multiple
 * saves and easy restoration to the most recent state.
 *
 * @author: Bryan Ong
 *
 */
public class PlayerSnapshot implements Stateful {

    /**
     * A stack that stores the saved states of the player.
     */
    private final LinkedList<PlayerState> SAVED_STATES = new LinkedList<>();



    /**
     * Saves the current state of the attacking actor (player) including health, mana,
     * and strength into the stack of saved states.
     *
     * @param attacker the Actor executing the state saving
     * @param target   the Actor targeted by the action
     * @param map      the GameMap where the actors are located
     * @return a message indicating the save state happened
     */
    @Override
    public String saveState(Actor attacker, Actor target, GameMap map) {
        int health = attacker.getAttribute(BaseActorAttributes.HEALTH);
        int mana = attacker.getAttribute(BaseActorAttributes.MANA);
        int strength = attacker.getAttribute(ExtendedBaseActorAttributes.STRENGTH);
        SAVED_STATES.push(new PlayerState(health, mana, strength));

        return "Remember thou must die!";
    }


    /**
     * Restores the most recent saved state of the attacking actor (player)
     * by updating their health, mana, and strength attributes to match
     * the values stored in the last PlayerState.
     *
     * @param attacker the Actor executing the state restoration
     * @param target   the Actor targeted by the action
     * @param map      the GameMap where the actors are located
     * @return a message indicating the restore state happened
     */
    @Override
    public String restoreState(Actor attacker, Actor target, GameMap map) {
        if (!SAVED_STATES.isEmpty()) {
            PlayerState state = SAVED_STATES.pop();
            attacker.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.UPDATE, state.getHEALTH());
            attacker.modifyAttribute(BaseActorAttributes.MANA, ActorAttributeOperations.UPDATE, state.getMANA());
            attacker.modifyAttribute(ExtendedBaseActorAttributes.STRENGTH, ActorAttributeOperations.UPDATE, state.getSTRENGTH());

            return "Remember thou art mortal!";
        }
        return "";
    }
}
