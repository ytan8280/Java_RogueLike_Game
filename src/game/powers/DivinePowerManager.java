package game.powers;

/**
 * The DivinePowerManager class is responsible for managing the current divine power
 * of an entity. It allows for the retrieval and updating of the entity's active divine power.
 *
 * @author: Gurgobind Singh
 */
public class DivinePowerManager {
    /**
     * The current divine power held by the entity.
     */
    private DivinePower currentDivinePower;

    /**
     * Constructor that initializes the DivinePowerManager with an initial divine power.
     *
     * @param initialPower the starting divine power to be assigned
     */
    public DivinePowerManager(DivinePower initialPower) {
        this.currentDivinePower = initialPower;
    }

    /**
     * Retrieves the current divine power of the entity.
     *
     * @return the current divine power
     */
    public DivinePower getCurrentDivinePower() {
        return currentDivinePower;
    }

    /**
     * Updates the current divine power with a new divine power.
     *
     * @param newPower the new divine power to set as the current power
     */
    public void setCurrentDivinePower(DivinePower newPower) {
        this.currentDivinePower = newPower;
    }

}
