package Battle;

import Droids.Droid;
import Arena.Arena;

public class BattleSettings {
    private Arena arena;

    public BattleSettings(Arena arena) {
        this.arena = arena;
    }

    public void applyModifiers(Droid droid) {
        droid.setAvoidance(droid.getAvoidance() + arena.getAvoidanceModifier());
        droid.setAttackDamage((int) (droid.getAttackDamage() * (1 + arena.getDamageModifier())));
    }
}
