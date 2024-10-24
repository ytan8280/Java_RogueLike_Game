package game.tradeables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TradeAction;

public abstract class Remembrance extends Item implements TradeableItem{

    public Remembrance(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    @Override
    public abstract String trade(Actor actor, GameMap map);

}
