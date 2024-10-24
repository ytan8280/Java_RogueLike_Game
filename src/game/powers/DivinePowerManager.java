package game.powers;

public class DivinePowerManager {
    private DivinePower currentDivinePower;

    // Constructor initializes with the initial divine power
    public DivinePowerManager(DivinePower initialPower) {
        this.currentDivinePower = initialPower;
    }

    // Getter for the current divine power
    public DivinePower getCurrentDivinePower() {
        return currentDivinePower;
    }

    // Setter for updating the current divine power
    public void setCurrentDivinePower(DivinePower newPower) {
        this.currentDivinePower = newPower;
    }
}

