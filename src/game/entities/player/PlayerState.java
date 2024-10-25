package game.entities.player;

/**
 * PlayerState represents the saved state of an actor (player) in the game.
 * This class is used to store the current values of the player's health, mana,
 * and strength attributes at a specific point in time, allowing for state restoration
 * during gameplay.
 *
 * @author: Bryan Ong
 *
 */
public class PlayerState {

    /**
     * Represents the health of the player.
     */
    private final int HEALTH;

    /**
     * Represents the mana of the player.
     */
    private final int MANA;

    /**
     * Represents the strength of the player.
     */
    private final int STRENGTH;


    /**
     * Constructs a new PlayerState with the specified health, mana,
     * and strength values.
     *
     * @param health the health value of the player
     * @param mana   the mana value of the player
     * @param strength the strength value of the player
     */
    public PlayerState(int health, int mana, int strength) {
        this.HEALTH = health;
        this.MANA = mana;
        this.STRENGTH = strength;
    }

    /**
     * Returns the health value of the player.
     *
     * @return the health value
     */
    public int getHEALTH() {
        return HEALTH;
    }

    /**
     * Returns the mana value of the player.
     *
     * @return the mana value
     */
    public int getMANA() {
        return MANA;
    }

    /**
     * Returns the strength value of the player.
     *
     * @return the strength value
     */
    public int getSTRENGTH() {
        return STRENGTH;
    }
}