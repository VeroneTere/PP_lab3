package Battle;

import Droids.Droid;
import Arena.Arena;

public class DroidVsDroid {
    private Droid droid1;
    private Droid droid2;
    private BattleSettings battleSettings;

    public DroidVsDroid(Droid droid1, Droid droid2, Arena arena) {
        this.droid1 = droid1;
        this.droid2 = droid2;
        this.battleSettings = new BattleSettings(arena);
        battleSettings.applyModifiers(droid1);
        battleSettings.applyModifiers(droid2);
    }

    public void startBattle() {
        StringBuilder battleLog = new StringBuilder();
        battleLog.append("Початок битви: ").append(droid1.getName()).append(" та ").append(droid2.getName()).append("\n");
        while (droid1.isAlive() && droid2.isAlive()) {
            // Атака дроїда 1
            int damage1 = droid1.attack();
            if (!droid2.takeDamage(damage1)) {
                battleLog.append(droid1.getName()).append(" наносить удар ").append(droid2.getName())
                        .append(" зазнає ").append(damage1).append(" шкоди! \n");
            }

            if (!droid2.isAlive()) break;

            // Атака дроїда 2
            int damage2 = droid2.attack();
            if (!droid1.takeDamage(damage2)) {
                battleLog.append(droid2.getName()).append(" наносить удар ").append(droid1.getName())
                        .append(" зазнає ").append(damage2).append(" шкоди! \n");
            }
        }

        battleLog.append(droid1.isAlive() ? droid1.getName() : droid2.getName())
                .append(" перемагає у битві!\n");
        System.out.println(battleLog.toString());
    }
}
