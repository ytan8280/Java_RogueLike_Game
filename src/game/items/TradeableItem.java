package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.attributes.Ability;

public abstract class TradeableItem extends Item implements Tradeable {
    private final String itemId;

    public TradeableItem(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.addCapability(Ability.CAN_TRADE);
        this.itemId = name;
    }

    public String getItemId() {
        return itemId;
    }

    @Override
    public abstract String trade(Actor actor, GameMap map);

}
