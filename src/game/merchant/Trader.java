package game.merchant;

public interface Trader {
    void addToShop(Buyable buyable);
    void removeFromShop(Buyable buyable);
}
