package game.weapons;

/**
 * Class representing the Great Knife, a specific weapon item in the game.
 * This class extends the abstract `WeaponItem` class and defines the properties
 * for the Great Knife weapon, including its name, display character, damage, verb,
 * hit rate, and required strength.
 *
 * @author: Gurgobind Singh
 */
public class GreatKnife extends WeaponItem
{
    /**
     * Constructor.
     * Initializes the Great Knife weapon with predefined attributes such as
     * its name, display character, damage, verb, hit rate, and minimum strength required.
     */
    public GreatKnife()
    {
        super("Great Knife", '†', 75, "stabs", 60, 5);
    }

}
