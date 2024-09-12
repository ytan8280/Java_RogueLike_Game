package game.weapons;

/**
 * Class representing the Short Sword, a specific weapon item in the game.
 * This class extends the abstract `WeaponItem` class and defines the properties
 * for the Short Sword weapon, including its name, display character, damage, verb,
 * hit rate, and required strength.
 *
 * @author: Gurgobind Singh
 */
public class ShortSword extends WeaponItem
{
    /**
     * Constructor.
     * Initializes the Short Sword weapon with predefined attributes such as
     * its name, display character, damage, verb, hit rate, and minimum strength required.
     */
    public ShortSword()
    {
        super("Short Sword", '!', 100, "slashes", 75, 10);
    }

}
