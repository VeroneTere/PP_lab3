package Interface;

import Droids.Droid;
import java.util.List;

public class Interface {

    // ANSI Colors
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_CYAN = "\u001B[36m";

    /**
     * Генерує кольоровий рядок здоров'я
     * @param droid Дроїд
     * @return String, що представляє рядок здоров'я
     */
    public static String getHealthBar(Droid droid) {
        int currentHealth = droid.getHealth();
        int maxHealth = droid.getMaxHealth();
        // Запобігання діленню на нуль, якщо maxHealth 0
        float percentage = (maxHealth > 0) ? (float) currentHealth / maxHealth : 0;
        int barLength = 20; // 20 символів
        int filledLength = (int) (barLength * percentage);

        // Вирівнювання імені дроїда
        String name = String.format("%-15s", droid.getName());
        // Додаємо колір до імені в залежності від стану
        String nameColor = droid.isAlive() ? ANSI_CYAN : ANSI_RED;

        StringBuilder bar = new StringBuilder();
        bar.append(nameColor + name + ANSI_RESET + " [");

        String barColor;
        if (percentage <= 0.3) {
            barColor = ANSI_RED;
        } else if (percentage <= 0.7) {
            barColor = ANSI_YELLOW;
        } else {
            barColor = ANSI_GREEN;
        }

        bar.append(barColor);
        for (int i = 0; i < filledLength; i++) {
            bar.append("█"); // Суцільний блок
        }
        for (int i = 0; i < barLength - filledLength; i++) {
            bar.append(" "); // Порожнє місце
        }
        bar.append(ANSI_RESET);
        bar.append("] ");

        // Форматуємо HP для вирівнювання
        String hpStats = String.format("%3d/%-3d", currentHealth, maxHealth);
        bar.append(barColor);
        bar.append(hpStats + " HP");
        bar.append(ANSI_RESET);

        return bar.toString();
    }

    /**
     * Друк інформації про атаку
     */
    public static void printAttack(String attackerName, String targetName, int damage, boolean avoided) {
        if (avoided) {
            System.out.println(ANSI_YELLOW + "  ⚔ " + attackerName + ANSI_RESET + " атакує " + ANSI_CYAN + targetName + ANSI_RESET + ", але " + ANSI_CYAN + targetName + ANSI_GREEN + " УХИЛИВСЯ!" + ANSI_RESET);
        } else {
            System.out.println(ANSI_YELLOW + "  ⚔ " + attackerName + ANSI_RESET + " атакує " + ANSI_CYAN + targetName + ANSI_RESET + " і наносить " + ANSI_RED + damage + " шкоди!" + ANSI_RESET);
        }
    }

    /**
     * Друк інформації про лікування
     */
    public static void printHeal(String droidName, int healAmount) {
        System.out.println(ANSI_GREEN + "  ✚ " + droidName + " зцілено на " + healAmount + " HP!" + ANSI_RESET);
    }

    /**
     * Друк смерті
     */
    public static void printDeath(String droidName) {
        System.out.println(ANSI_RED + "  ☠ " + droidName + " знищено!" + ANSI_RESET);
    }


    /**
     * Друк повної інформації про дроїда
     */
    public static void printDroidInfo(Droid droid) {
        System.out.println("." + ANSI_CYAN + "------------------------------------------" + ANSI_RESET + ".");
        System.out.println(getHealthBar(droid));
        System.out.println(ANSI_RED + "   Атака: " + droid.getAttackDamage() + ANSI_RESET);
        System.out.println(ANSI_BLUE + "   Броня: " + droid.getArmor() + ANSI_RESET);
        System.out.println(ANSI_GREEN + "   Ухилення: " + (int)(droid.getAvoidance() * 100) + "%" + ANSI_RESET);
        System.out.println("'" + ANSI_CYAN + "------------------------------------------" + ANSI_RESET + "'");
    }

    /**
     * Друк заголовку битви
     */
    public static void printBattleStart(String name1, String name2) {
        System.out.println("\n" + ANSI_RED + "========================================");
        System.out.println("    БИТВА ПОЧАЛАСЯ: " + ANSI_YELLOW + name1 + ANSI_RESET + " vs " + ANSI_YELLOW + name2);
        System.out.println(ANSI_RED + "========================================" + ANSI_RESET + "\n");
    }

    /**
     * Друк заголовку битви команд
     */
    public static void printBattleStart(List<Droid> team1, List<Droid> team2) {
        System.out.println("\n" + ANSI_RED + "========================================");
        System.out.println("         КОМАНДНА БИТВА ПОЧАЛАСЯ!      ");
        System.out.println(ANSI_RED + "========================================" + ANSI_RESET + "\n");
        System.out.println(ANSI_GREEN + "Команда 1:" + ANSI_RESET);
        for(Droid d : team1) System.out.println("  " + getHealthBar(d));
        System.out.println(ANSI_RED + "\nКоманда 2:" + ANSI_RESET);
        for(Droid d : team2) System.out.println("  " + getHealthBar(d));
        System.out.println("\n" + ANSI_CYAN + "----------------------------------------" + ANSI_RESET + "\n");
    }

    /**
     * Друк переможця
     */
    public static void printWinner(String winnerName) {
        System.out.println("\n" + ANSI_GREEN + "========================================");
        System.out.println("    ПЕРЕМОЖЕЦЬ: " + ANSI_YELLOW + winnerName + "!");
        System.out.println(ANSI_GREEN + "========================================" + ANSI_RESET + "\n");
    }

    /**
     * Друк переможця (команди)
     */
    public static void printWinner(String winnerName, List<Droid> winningTeam) {
        System.out.println("\n" + ANSI_GREEN + "========================================");
        System.out.println("    " + winnerName + " ПЕРЕМОГЛА!");
        System.out.println(ANSI_GREEN + "========================================" + ANSI_RESET);
        System.out.println(ANSI_YELLOW + "Вижили:" + ANSI_RESET);
        for(Droid d : winningTeam) {
            if (d.isAlive()) {
                System.out.println("  " + getHealthBar(d));
            }
        }
        System.out.println();
    }
}