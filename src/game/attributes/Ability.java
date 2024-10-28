package game.attributes;

/**
 * Use this enum to represent abilities.
 * Example #1: if the player is capable jumping over walls, you can attach Ability.WALL_JUMP to the player class
 *
 * @author: Gurgobind Singh
 * Modified by: Tan Yan Yi
 */
public enum Ability
{
    ENTER_GROUND, // Indicates the actor can enter the ground
    FIRE_RESISTANT,   // Indicates the actor / ground cannot be burned
    PICK_UP_WEAPON, // Indicates the actor can pick up weapon
    POISON_RESISTANT, // Indicates the actor cannot be poisoned
    CAN_TRADE, // Indicates the actor can trade the items to a suspicious trader
    IMMORTAL, // Indicates the actor cannot die / lose hit points
    CAN_BE_SOLD_TO, // Indicates items can be sold to the actor (non-player actors)
    CAN_BUY, // Indicates items can be bought by the actor
}