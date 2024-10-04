package game.entities;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actions.ConsumeAction;
import game.behaviours.WanderBehaviour;
import game.consumables.Consumable;
import game.effects.ScarabEffect;
import game.entities.enemies.Enemy;
import game.items.CrimsonTear;

public class Scarab extends Enemy implements Consumable {
    private static final int EXPLOSION_DAMAGE = 25;

    public Scarab() {
        super("Scarab", 'b', 25);
        this.behaviours.put(999, new WanderBehaviour());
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
