package game.tradeables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;
import game.effects.Regeneration;
import game.weapons.FurnaceEngine;

public class RemembranceOfFurnaceGolem extends Remembrance {

    public RemembranceOfFurnaceGolem() {
        super("Remembrance of the Furnace Golem", '*', true);
        this.addCapability(Ability.CAN_TRADE);
    }

    @Override
    public String trade(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        actor.addStatusEffect(new Regeneration());
        actor.addItemToInventory(new FurnaceEngine(null));
        return actor + " traded " + this + " for Furnace Engine.\n" + this + " has been removed from " + actor + "'s inventory.\n"
                + "Furnace Engine is added to " + actor + "'s inventory. " + actor + " feels rejuvenated.";
    }

}
