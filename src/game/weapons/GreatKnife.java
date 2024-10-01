package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.PickUpAction;
import game.attributes.Ability;
import game.attributes.ExtendedBaseActorAttributes;
import game.weapons.weaponArt.WeaponArt;

/**
 * Class representing the Great Knife, a specific weapon item in the game.
 * This class extends the abstract `WeaponItem` class and defines the properties
 * for the Great Knife weapon, including its name, display character, damage, verb,
 * hit rate, and required strength.
 *
 * @author: Gurgobind Singh, Bryan Ong
 */
public class GreatKnife extends WeaponItem
{
    private final int STRENGTH_POINT = 5;

    /**
     * Constructor.
     * Initializes the Great Knife weapon with predefined attributes such as
     * its name, display character, damage, verb, hit rate, and minimum strength required.
     */
    public GreatKnife(WeaponArt weaponArt)
    {
        super("Great Knife", '†', 75, "stabs", 60, weaponArt);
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
            if (actor.getAttribute(ExtendedBaseActorAttributes.STRENGTH) >= STRENGTH_POINT) {
                return new PickUpAction(this);
            }
        }
        return null;
    }
}
