package game.powers;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ExplodeAction;
import game.attributes.Status;

import java.util.Random;

public class Lightning implements DivinePower
{
    private final Random RANDOM = new Random();

    private static final int BOUNDARY = 100;

    private static final int FROST_CHANCE = 40;

    private static final int WIND_CHANCE = 80;

    private static final int DAMAGE = 50;

    @Override
    public String applySpecialAttack(Actor actor, Actor target, GameMap map)
    {
        String result = "";
        int newDamage = DAMAGE;

        if (map.locationOf(target).getGround().hasCapability(Status.BODY_OF_WATER))
        {
            newDamage = DAMAGE * 2;
            result += "The storm answers with a vengeful strike. Lightning surges forth, electrifying the ground itself.";
        }else{
            result += "The storm calms, but the tempest's fury remains latent, waiting to strike.";
        }

        ExplodeAction lightningAfterShock = new ExplodeAction(newDamage);
        lightningAfterShock.execute(actor, map);

        return result;

    }

    @Override
    public String getName()
    {
        return "Lightning";
    }

    @Override
    public DivinePower nextPower(Display display, Actor actor)
    {
        int chance = RANDOM.nextInt(BOUNDARY);
        DivinePower nextPower;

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

    @Override
    public String toString() {
        return "Lightning courses through the earth and sky. Beware the fury of the tempest, for none shall escape its wrath!";
    }
}
