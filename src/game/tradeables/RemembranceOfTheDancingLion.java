package game.tradeables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;
import game.powers.DivinePowerManager;
import game.powers.Wind;
import game.weapons.DivineBeastHead;

public class RemembranceOfTheDancingLion extends Remembrance {
    private final int MAX_HIT_POINTS_INCREASES = 50;
    private final int MAX_MANA_INCREASES = 100;

    public RemembranceOfTheDancingLion() {
        super("Remembrance of the Dancing Lion", '*', true);
        this.addCapability(Ability.CAN_TRADE);
    }

    @Override
    public String trade(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, MAX_HIT_POINTS_INCREASES);
        actor.modifyAttributeMaximum(BaseActorAttributes.MANA, ActorAttributeOperations.INCREASE, MAX_MANA_INCREASES);

        DivinePowerManager divinePowerManager = new DivinePowerManager(new Wind());
        actor.addItemToInventory(new DivineBeastHead(null, divinePowerManager));
        return actor + " traded " + this + " for Divine Beast Head.\n" + this + " has been removed from " + actor + "'s inventory.\n"
                + "Divine Beast Head is added to " + actor + "'s inventory.\n" + actor + "'s maximum health and mana has been increased by "
                + MAX_HIT_POINTS_INCREASES + " and " + MAX_MANA_INCREASES + " points.";
    }

}