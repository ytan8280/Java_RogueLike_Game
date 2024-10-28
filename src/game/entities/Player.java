package game.entities;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.equipment.EquipmentSlot;
import edu.monash.fit2099.engine.actors.equipment.Equippable;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import game.attributes.Ability;
import game.attributes.ExtendedBaseActorAttributes;
import game.attributes.Status;
import game.utility.FancyMessage;
import game.weapons.BareFist;

import java.util.Arrays;
import java.util.List;

/**
 * Class representing the Player.
 * The Player class extends the Actor class and represents the main character controlled by the player.
 * It includes attributes like mana, strength, and hit points, and supports actions that the player can perform during their turn.
 * It also includes custom behavior for when the player is unconscious, printing a special "You Died" message when the player dies.
 * Created by:
 * @author Adrian Kristanto
 * Modified by: Gurgobind Singh, Tan Yan Yi, Bryan Ong
 *
 */
public class Player extends Actor
{
    private static final float DEFENCE_DAMAGE_REDUCTION_PERCENTAGE = 0.02f;

    /**
     * Constructor.
     * Initializes the player's attributes like name, display character, hit points, mana, and strength.
     * Adds default capabilities such as being hostile to enemies, entering floors, and picking up weapons.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hit points
     * @param mana        Player's starting mana points
     * @param strength    Player's starting strength points
     */
    public Player(String name, char displayChar, int hitPoints, int mana, int strength)
    {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.ENTER_GROUND);
        this.addCapability(Ability.PICK_UP_WEAPON);
        this.addCapability(Ability.CAN_BUY);
        this.setIntrinsicWeapon(new BareFist());
        this.addAttribute(BaseActorAttributes.MANA, new BaseActorAttribute(mana));
        this.addAttribute(ExtendedBaseActorAttributes.STRENGTH, new BaseActorAttribute(strength));
        this.addAttribute(ExtendedBaseActorAttributes.DEFENCE, new BaseActorAttribute(0));
    }

    /**
     * Returns the player's current mana.
     *
     * @return the player's mana
     */
    public int getMana()
    {
        return this.getAttribute(BaseActorAttributes.MANA);
    }

    /**
     * Returns the player's current strength.
     *
     * @return the player's strength
     */
    public int getStrength()
    {
        return this.getAttribute(ExtendedBaseActorAttributes.STRENGTH);
    }

    /**
     * Returns the player's current defence.
     *
     * @return the player's defence
     */
    public int getDefence()
    {
        return this.getAttribute(ExtendedBaseActorAttributes.DEFENCE);
    }

    /**
     * Returns the player's current name and hit points.
     * It uses the `toString()` method of the superclass to include both the name and current hit points.
     *
     * @return the player's name and hit points
     */
    public String getNameAndHitPoints()
    {
        return super.toString();
    }

    /**
     * Returns the player's maximum mana.
     * This method uses the `getAttributeMaximum()` to get the maximum possible mana value.
     *
     * @return the player's maximum mana
     */
    public int getMaxMana()
    {
        return this.getAttributeMaximum(BaseActorAttributes.MANA);
    }

    /**
     * Overriding the unconscious method to include the "You Died" message.
     * When the player falls unconscious (i.e., hit points reach zero), it appends the "You Died" message to the default unconscious message.
     *
     * @param actor the actor responsible for the player's unconscious state (if any).
     * @param map   the map where the player fell unconscious.
     * @return a string containing the "You Died" message followed by additional details of unconsciousness.
     */
    @Override
    public String unconscious(Actor actor, GameMap map)
    {
        return FancyMessage.YOU_DIED + super.unconscious(actor, map);
    }

    /**
     * Overriding the unconscious method to include the "You Died" message.
     * When the player falls unconscious (i.e., hit points reach zero), it appends the "You Died" message to the default unconscious message.
     *
     * @param map where the actor fell unconscious
     * @return a string containing the "You Died" message followed by additional details of unconsciousness.
     */
    @Override
    public String unconscious(GameMap map)
    {
        return FancyMessage.YOU_DIED + super.unconscious(map);
    }

    /**
     * Reduces the player's hit points based on incoming damage, taking into account the player's defence.
     * The damage is reduced by a percentage determined by the player's defence attribute.
     *
     * @param damage the amount of damage to be inflicted on the player
     */
    @Override
    public void hurt(int damage) {
        int newDamage = Math.max(0, damage - Math.round(damage * DEFENCE_DAMAGE_REDUCTION_PERCENTAGE * getDefence()));
        super.hurt(newDamage);
    }

    /**
     * Displays the player's equipment on the given display.
     * It checks each equipment slot and prints the item or "NONE" if empty.
     *
     * @param display the display used to show equipment information
     */
    public void displayEquipment(Display display) {
        display.println("Equipment:");

        display.print("Helmet: ");
        Equippable helmet = getEquipment().getArmour(EquipmentSlot.HELMET);
        if (helmet == null) {
            display.println("NONE");
        } else {
            display.println(helmet.toString());
        }

        display.print("Chestplate: ");
        Equippable chestplate = getEquipment().getArmour(EquipmentSlot.CHESTPLATE);
        if (chestplate == null) {
            display.println("NONE");
        } else {
            display.println(chestplate.toString());
        }

        display.print("Leggings: ");
        Equippable leggings = getEquipment().getArmour(EquipmentSlot.LEGGINGS);
        if (leggings == null) {
            display.println("NONE");
        } else {
            display.println(leggings.toString());
        }

        display.print("Boots: ");
        Equippable boots = getEquipment().getArmour(EquipmentSlot.BOOTS);
        if (boots == null) {
            display.println("NONE");
        } else {
            display.println(boots.toString());
        }

        display.print("Accessories: ");
        List<Equippable> accessories = getEquipment().getAccessories();
        if (accessories.isEmpty()) {
            display.println("NONE");
        } else {
            display.println(Arrays.toString(accessories.toArray()));
        }
    }

    /**
     * Defines the player's actions for the current turn.
     * This method is called each turn to determine what the player will do. It displays the player's name, current hit points, mana, strength, defence, balance, and equipment.
     * If there is a next action queued from the previous turn, it will execute that. Otherwise, the player is shown a menu to choose an action.
     *
     * @param actions    the list of possible actions the player can take during this turn.
     * @param lastAction the last action the player took (useful for determining if there is a follow-up action).
     * @param map        the current map the player is on.
     * @param display    the display used to print game output to the player.
     * @return the action to be performed for this turn.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        display.println(getNameAndHitPoints());
        display.println("Mana: (" + getMana() + "/" + getMaxMana() + ")");
        display.println("Strength: " + getStrength());
        display.println("Defence: " + getDefence());
        display.println("Balance: " + getBalance());
        displayEquipment(display);

        if (!isConscious()) {
            display.println(FancyMessage.YOU_DIED);
            System.exit(0);
        }

        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);

    }

}
