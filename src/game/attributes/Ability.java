package game.attributes;

/**
 * Use this enum to represent abilities.
 * Example #1: if the player is capable jumping over walls, you can attach Ability.WALL_JUMP to the player class
 *
 * Modified by: Gurgobind Singh
 */
public enum Ability
{
    ENTER_FLOOR, // Indicates the actor can enter the floor
    FIRE_RESISTANT,   // Indicates the actor / ground cannot be burned
    PICK_UP_WEAPON // Indicates the actor can pick up weapon

}