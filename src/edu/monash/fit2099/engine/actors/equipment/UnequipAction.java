package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class UnequipAction extends Action {
    private final Equippable equippable;

    public UnequipAction(Equippable equippable) {
        this.equippable = equippable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        equippable.onUnequip(actor, map);
        return actor + " unequipped " + equippable;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " unequips " + equippable;
    }
}
