package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.consumerables.Consumable;
import game.effects.Regeneration;

public class CrimsonTear extends Item implements Consumable {
    public CrimsonTear() {
        super("Crimson Tear", '*', true);
    }

    @Override
    public String consume(Actor actor, GameMap map) {
        actor.addStatusEffect(new Regeneration());
        return actor + "consumes " + this + " giving them the Regeneration status effect.";
    }
}
