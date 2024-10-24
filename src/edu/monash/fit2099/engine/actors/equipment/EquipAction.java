package edu.monash.fit2099.engine.actors.equipment;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class EquipAction extends Action {
    private final Equippable equippable;

    public EquipAction(Equippable equippable) {
        this.equippable = equippable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        equippable.onEquip(actor, map);
        return actor + " equipped " + equippable;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " equips " + equippable;
    }
}
