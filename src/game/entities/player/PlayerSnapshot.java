package game.entities.player;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.ExtendedBaseActorAttributes;
import game.entities.Stateful;
import game.entities.player.PlayerState;

import java.util.LinkedList;

public class PlayerSnapshot implements Stateful {

    private final LinkedList<PlayerState> SAVED_STATES = new LinkedList<>();


    @Override
    public String saveState(Actor attacker, Actor target, GameMap map) {
        int health = attacker.getAttribute(BaseActorAttributes.HEALTH);
        int mana = attacker.getAttribute(BaseActorAttributes.MANA);
        int strength = attacker.getAttribute(ExtendedBaseActorAttributes.STRENGTH);
        SAVED_STATES.push(new PlayerState(health, mana, strength));

        return "Remember thou must die!";
    }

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
