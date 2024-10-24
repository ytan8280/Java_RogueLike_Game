package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.behaviours.BiteBehaviour;
import game.powers.DivinePowerManager;
import game.weapons.weaponArt.WeaponArt;

public class DivineBeastHead extends WeaponItem {
    private DivinePowerManager divinePowerManager;

    // Constructor
    public DivineBeastHead(WeaponArt weaponArt, DivinePowerManager divinePowerManager) {
        super("Divine Beast Head", '$', 15, "chomps", 30, weaponArt);
        this.divinePowerManager = divinePowerManager;
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        // Use the current divine power during the bite attack
        BiteBehaviour biteBehaviour = new BiteBehaviour(target, divinePowerManager);

        // Execute the bite action with the current divine power
        String result = biteBehaviour.execute(attacker, map);

        return result;
    }
}


