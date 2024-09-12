package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.Location;
import game.attributes.Ability;
import game.actions.AttackAction;
import game.attributes.ExtendedBaseActorAttributes;

import java.util.Random;

/**
 * Class representing items that can be used as a weapon.
 * This abstract class extends the `Item` class and implements the `Weapon` interface, providing basic functionality for weapon items,
 * including attack actions, pick-up actions, and checking for strength requirements.
 *
 * Modified by: Gurgobind Singh
 */
public abstract class WeaponItem extends Item implements Weapon
{
    /**
     * The default multiplier for the damage dealt by this weapon.
     * This value is used when no specific multiplier is set.
     */
    private static final float DEFAULT_DAMAGE_MULTIPLIER = 1.0f;

    /**
     * The base amount of damage this weapon deals.
     */
    private int damage;

    /**
     * The probability of the weapon hitting its target, represented as a percentage.
     */
    private int hitRate;

    /**
     * The verb associated with the weapon, used to describe the action of using it (e.g., "slashes", "stabs").
     */
    private final String verb;

    /**
     * The damage multiplier for this weapon, which can modify the base damage amount.
     */
    private float damageMultiplier;

    /**
     * The strength points required to pick up this weapon.
     */
    private int strengthPoint;

    /**
     * Constructor.
     * Initializes a weapon item with its name, display character, damage, verb, hit rate, and strength point requirement.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     * @param strengthPoint The minimum strength required for the player to perform an action, such as picking up a weapon.
     */
    public WeaponItem(String name, char displayChar, int damage, String verb, int hitRate, int strengthPoint)
    {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.damageMultiplier = DEFAULT_DAMAGE_MULTIPLIER;
        this.strengthPoint = strengthPoint;

    }

    /**
     * Executes the attack action using this weapon.
     * It checks the hit probability and applies damage to the target if the hit is successful.
     * Otherwise, it returns a miss message.
     *
     * @param attacker the actor who is performing the attack
     * @param target   the target being attacked
     * @param map      the current game map
     * @return a string describing the outcome of the attack (hit or miss, and damage dealt)
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map)
    {
        Random rand = new Random();
        if (!(rand.nextInt(100) < this.hitRate))
        {
            return attacker + " misses " + target + ".";
        }

        target.hurt(Math.round(damage * damageMultiplier));

        return String.format("%s %s %s for %d damage", attacker, verb, target, damage);
    }

    /**
     * Provides a `PickUpAction` for the actor if they meet the necessary requirements.
     * The actor must have the `PICK_UP_WEAPON` ability and meet the minimum strength requirement to pick up this weapon.
     *
     * @param actor the actor attempting to pick up the weapon
     * @return a `PickUpAction` if the actor can pick up the weapon, or `null` if they cannot
     */
    @Override
    public PickUpAction getPickUpAction(Actor actor)
    {
        if (actor.hasCapability(Ability.PICK_UP_WEAPON)) {
            if (actor.getAttribute(ExtendedBaseActorAttributes.STRENGTH) >= strengthPoint) {
                return new PickUpAction(this);
            }
        }
        return null;
    }

    /**
     * Determines the allowable actions that can be performed with this weapon.
     * By default, it includes an `AttackAction` that can be used to attack another actor.
     *
     * @param otherActor the actor holding or interacting with the weapon
     * @param location   the current location of the weapon
     * @return an `ActionList` containing the available actions for this weapon
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location)
    {
        ActionList actions = new ActionList(new AttackAction(otherActor, location.toString(), this));
        return actions;
    }

}
