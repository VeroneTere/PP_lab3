package Battle;

import Droids.Droid;
import Arena.Arena;
import Interface.Interface; // Імпортуємо візуалізатор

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
        // StringBuilder battleLog = new StringBuilder(); // Більше не потрібен
        Interface.printBattleStart(droid1.getName(), droid2.getName());
        System.out.println(Interface.getHealthBar(droid1));
        System.out.println(Interface.getHealthBar(droid2) + "\n");

        while (droid1.isAlive() && droid2.isAlive()) {

            // Атака дроїда 1
            int damage1 = droid1.attack();
            boolean avoided1 = droid2.takeDamage(damage1);
            Interface.printAttack(droid1.getName(), droid2.getName(), damage1, avoided1);
            if (!avoided1) {
                System.out.println("  " + Interface.getHealthBar(droid2));
            }

            if (!droid2.isAlive()) {
                Interface.printDeath(droid2.getName());
                break;
            }

            // Атака дроїда 2
            int damage2 = droid2.attack();
            boolean avoided2 = droid1.takeDamage(damage2);
            Interface.printAttack(droid2.getName(), droid1.getName(), damage2, avoided2);
            if (!avoided2) {
                System.out.println("  " + Interface.getHealthBar(droid1));
            }

            if (!droid1.isAlive()) {
                Interface.printDeath(droid1.getName());
                break;
            }

            // Додамо паузу, щоб бій було видно
            try {
                Thread.sleep(1000); // Пауза 1 секунда
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        Interface.printWinner(droid1.isAlive() ? droid1.getName() : droid2.getName());
        // System.out.println(battleLog.toString()); // Більше не потрібно
    }
}