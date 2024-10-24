package game.weapons.weaponArt;

/**
 * Inner class representing the saved state of the actor.
 */
public class PlayerState {
    private final int HEALTH;
    private final int MANA;
    private final int STRENGTH;

    public PlayerState(int health, int mana, int strength) {
        this.HEALTH = health;
        this.MANA = mana;
        this.STRENGTH = strength;
    }

    public int getHEALTH() {
        return HEALTH;
    }

    public int getMANA() {
        return MANA;
    }

    public int getSTRENGTH() {
        return STRENGTH;
    }
}