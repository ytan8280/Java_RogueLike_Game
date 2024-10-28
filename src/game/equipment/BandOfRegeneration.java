package game.equipment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.merchant.Buyable;
import game.merchant.Trader;
import game.utility.RandomChance;

/**
 * Class representing a Band of Regeneration accessory that can heal an actor over time.
 * This class extends the Accessory class and implements the Buyable interface.
 */
public class BandOfRegeneration extends Accessory implements Buyable {
    private static final int HEALING_CHANCE = 10; // Percentage chance to heal each tick
    private static final int HEALING_AMOUNT = 5;  // Amount of health restored

    /**
     * Constructor for BandOfRegeneration.
     * Initializes the accessory with a name, display character, and portability.
     */
    public BandOfRegeneration() {
        super("Band of Regeneration", 'ö', true);
    }

    /**
     * Called every tick when the band is equipped.
     * There is a chance to heal the actor.
     *
     * @param actor the actor equipped with this band
     * @param map   the map where the actor is located
     */
    @Override
    public void tickEquipped(Actor actor, GameMap map) {
        // Generate a random number to determine if healing occurs
        if (RandomChance.isEventHappening(HEALING_CHANCE)) {
            actor.heal(HEALING_AMOUNT); // Heal the actor if the condition is met
        }
    }

    /**
     * Returns the buy price of the Band of Regeneration.
     *
     * @return the price at which the band can be purchased
     */
    @Override
    public int getBuyPrice() {
        return 15; // Price for buying the accessory
    }

    /**
     * Executes the buying process when an actor buys the Band of Regeneration.
     *
     * @param buyer  the actor buying the band
     * @param seller the trader selling the band
     * @param map    the map where the transaction takes place
     * @return a message indicating the result of the buy action
     */
    @Override
    public String buy(Actor buyer, Trader seller, GameMap map) {
        buyer.addItemToInventory(this);  // Add the band to the buyer's inventory
        seller.removeFromShop(this);      // Remove the band from the seller's inventory
        buyer.deductBalance(getBuyPrice()); // Deduct the buy price from the buyer's balance
        return ""; // Optionally, return a message confirming the purchase
    }
}
