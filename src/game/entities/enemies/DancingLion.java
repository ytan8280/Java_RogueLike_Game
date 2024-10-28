package game.entities.enemies;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.BiteBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;
import game.attributes.Status;
import game.powers.DivinePowerManager;
import game.ground.Gate;
import game.powers.Wind;
import game.items.RemembranceOfTheDancingLion;
import game.utility.Destination;
import game.utility.FancyMessage;

import java.util.List;
import java.util.ArrayList;

/**
 * A class representing the Dancing Lion enemy in the game, which is a divine beast.
 * The Dancing Lion has special behaviors such as wandering around, following hostile actors,
 * and biting them using its divine powers.
 *
 * @author: Gurgobind Singh
 */
public class DancingLion extends Enemy {

    /**
     * The manager for the divine powers of the Dancing Lion.
     */
    private final DivinePowerManager divinePowerManager;

    /**
     * The map where the Belurat Tower is located.
     */
    private GameMap beluratTowerMap;

    /**
     * Constructor for the Dancing Lion.
     * Initializes the enemy with a specific name, character representation, and health points.
     * Also assigns initial wandering behavior and initializes its divine power as Wind.
     *
     * @param beluratTowerMap the map where Belurat Tower is located, used when the lion is unconscious.
     */
    public DancingLion(GameMap beluratTowerMap) {
        super("Divine Beast Dancing Lion", 'S', 10000, 250);
        this.addBehaviour(999, new WanderBehaviour());
        this.beluratTowerMap = beluratTowerMap;
        this.divinePowerManager = new DivinePowerManager(new Wind());
    }

    /**
     * Overrides the allowableActions method to add behaviors when another actor interacts
     * with the Dancing Lion. If the interacting actor is hostile, the lion will start
     * following and biting the actor.
     *
     * @param otherActor the actor interacting with the Dancing Lion
     * @param direction the direction of the other actor relative to the Dancing Lion
     * @param map the current GameMap where the interaction occurs
     * @return an ActionList containing the allowable actions for the other actor
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            this.addBehaviour(997, new BiteBehaviour(otherActor, divinePowerManager));
            this.addBehaviour(998, new FollowBehaviour(otherActor));
        }

        return actions;
    }

    /**
     * This method is called when the Dancing Lion becomes unconscious.
     * It places a Gate at the lion's location that leads to the Belurat Tower and also its remembrance.
     *
     * @param actor the actor responsible for rendering the lion unconscious
     * @param map the map where the lion is located
     * @return a String describing the event of the lion becoming unconscious
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        List<Destination> returnDestinationsBeluratTower = new ArrayList<>();
        returnDestinationsBeluratTower.add(new Destination(beluratTowerMap.at(22, 0), FancyMessage.BELURAT_TOWER_SETTLEMENT));
        Location actorLocation = map.locationOf(this);
        if (actorLocation != null)
        {
            actorLocation.setGround(new Gate(returnDestinationsBeluratTower));
            actorLocation.addItem(new RemembranceOfTheDancingLion());
        }
        return this + " drops Remembrance of Dancing Lion.\n" + super.unconscious(actor, map);
    }
}
