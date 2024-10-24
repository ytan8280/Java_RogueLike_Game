package game.powers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ExplodeAction;
import game.attributes.Status;

import java.util.Random;

/**
 * The Lightning class represents a divine power associated with lightning strikes.
 * This power can deal high damage, especially if the target is near a body of water.
 * It can transition to Frost, Wind, or remain as Lightning based on a random chance.
 *
 * @author: Gurgobind Singh
 */
public class Lightning implements DivinePower {

    /**
     * Random number generator used for determining next power and handling random events.
     */
    private final Random RANDOM = new Random();

    /**
     * The boundary for generating random numbers (used for probability-based decisions).
     */
    private static final int BOUNDARY = 100;

    /**
     * The chance (in percentage) for the next power to be Frost.
     */
    private static final int FROST_CHANCE = 40;

    /**
     * The chance (in percentage) for the next power to be Wind.
     */
    private static final int WIND_CHANCE = 80;

    /**
     * The base damage dealt by the lightning strike.
     */
    private static final int DAMAGE = 50;

    /**
     * Applies the Lightning special attack, which deals high damage to the target.
     * If the target is near a body of water, the damage is doubled.
     *
     * @param actor the actor using the Lightning power
     * @param target the target actor being struck by the lightning
     * @param map the current game map, used to determine if the target is near water
     * @return a description of the special attack's outcome, indicating the damage dealt
     */
    @Override
    public String applySpecialAttack(Actor actor, Actor target, GameMap map) {
        String result = "";
        int newDamage = DAMAGE;

        // If the target is on water, double the damage
        if (map.locationOf(target).getGround().hasCapability(Status.BODY_OF_WATER)) {
            newDamage = DAMAGE * 2;
            result += "The storm answers with a vengeful strike. Lightning surges forth, electrifying the ground itself.";
        } else {
            result += "The storm calms, but the tempest's fury remains latent, waiting to strike.";
        }

        // Execute the explosion effect (simulates a powerful lightning strike)
        ExplodeAction lightningAfterShock = new ExplodeAction(newDamage);
        lightningAfterShock.execute(actor, map);

        return result;
    }

    /**
     * Retrieves the name of the divine power, "Lightning".
     *
     * @return the name of the divine power
     */
    @Override
    public String getName() {
        return "Lightning";
    }

    /**
     * Transitions to the next divine power based on a random chance.
     * There is a 40% chance to switch to Frost, a 40% chance to switch to Wind,
     * and a 20% chance to remain as Lightning.
     *
     * @param display the display used to notify the player of the power change
     * @param actor the actor transitioning to the next power
     * @return the next divine power, which could be Frost, Wind, or remain as Lightning
     */
    @Override
    public DivinePower nextPower(Display display, Actor actor) {
        int chance = RANDOM.nextInt(BOUNDARY);
        DivinePower nextPower;

        // Determine the next power based on random chance
        if (chance < FROST_CHANCE) {
            nextPower = new Frost();
        } else if (chance < WIND_CHANCE) {
            nextPower = new Wind();
        } else {
            nextPower = this; // remains Lightning
        }

        display.println(nextPower.toString());
        return nextPower;
    }

    /**
     * Returns a description of the Lightning power, highlighting its destructive and uncontrollable nature.
     *
     * @return a string representation of the Lightning power
     */
    @Override
    public String toString() {
        return "Lightning courses through the earth and sky. Beware the fury of the tempest, for none shall escape its wrath!";
    }

}
