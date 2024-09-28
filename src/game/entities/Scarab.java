package game.entities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actions.ConsumeAction;
import game.behaviours.WanderBehaviour;
import game.consumerables.Consumable;
import game.effects.ScarabEffect;
import game.items.CrimsonTear;

import java.util.HashMap;
import java.util.Map;

public class Scarab extends Actor implements Consumable {
    private static final int EXPLOSION_DAMAGE = 25;
    private final Map<Integer, Behaviour> behaviours = new HashMap<>();

    public Scarab() {
        super("Scarab", 'b', 25);
        this.behaviours.put(999, new WanderBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values())
        {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        actions.add(new ConsumeAction(otherActor, this));
        actions.add(new AttackAction(this, direction));
        return actions;
    }

    @Override
    public String consume(Actor actor, GameMap map) {
        this.unconscious(map);
        actor.addStatusEffect(new ScarabEffect());
        return "Scarab was eaten by " + actor + ". " + actor + " got a temporary health and mana boost.";
    }

    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location here = map.locationOf(this);
        for (Exit exit : here.getExits()) {
            Location there = exit.getDestination();
            if (map.isAnActorAt(there)) {
                map.getActorAt(there).hurt(EXPLOSION_DAMAGE);
            }
        }
        here.addItem(new CrimsonTear());
        return super.unconscious(actor, map) + " " + this + " exploded and dealt "
                + EXPLOSION_DAMAGE + " damage to all surrounding actors. "
                + this + " dropped a Crimson Tear.";
    }
}
