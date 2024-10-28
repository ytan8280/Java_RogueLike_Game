package game.merchant;

/**
 * Represents a Trader that can buy and sell items.
 */
public interface Trader {

    /**
     * Adds an item to the Trader's shop, making it available for purchase.
     *
     * @param buyable the item to add to the shop
     */
    void addToShop(Buyable buyable);

    /**
     * Removes an item from the Trader's shop, making it unavailable for purchase.
     *
     * @param buyable the item to remove from the shop
     */
    void removeFromShop(Buyable buyable);
}
