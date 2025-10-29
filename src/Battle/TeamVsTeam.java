package Battle;

import Droids.*;
import Interface.Interface; // Імпортуємо візуалізатор
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class TeamVsTeam {

    private List<Droid> team1;
    private List<Droid> team2;
    private Scanner scanner = new Scanner(System.in);
    private BufferedWriter writer;

    // Кольори для роздільника ходів
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_CYAN = "\u001B[36m";
    // Кольори для abilities
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_YELLOW = "\u001B[33m";


    public TeamVsTeam(List<Droid> team1, List<Droid> team2) {
        this.team1 = team1;
        this.team2 = team2;
        System.out.println(ANSI_CYAN + "--- Застосування командних здібностей ---" + ANSI_RESET);
        applySpecialAbilities(team1); // Виклик є
        applySpecialAbilities(team2); // Виклик є
        System.out.println(ANSI_CYAN + "----------------------------------------" + ANSI_RESET);
        try {
            writer = new BufferedWriter(new FileWriter("Fight_logs.txt"));
        } catch (IOException e) {
            System.err.println("Не вдалося відкрити файл для запису: " + e.getMessage());
        }
    }

    public void startBattle() {
        Interface.printBattleStart(team1, team2); // Візуальний старт
        boolean isTeam1Turn = Math.random() < 0.5;

        while (areTeamsAlive()) {
            if (isTeam1Turn) {
                System.out.println(ANSI_CYAN + "--- Хід Команди 1 ---" + ANSI_RESET);
                Droid attacker = chooseAttacker(team1);
                Droid target = chooseTarget(team2);
                processAttack(attacker, target, team2);
            } else {
                System.out.println(ANSI_CYAN + "--- Хід Команди 2 ---" + ANSI_RESET);
                Droid attacker = chooseAttacker(team2);
                Droid target = chooseTarget(team1);
                processAttack(attacker, target, team1);
            }

            isTeam1Turn = !isTeam1Turn;

            // Пауза та роздільник
            try {
                Thread.sleep(1000); // 1 секунда
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(ANSI_CYAN + "----------------------------------------" + ANSI_RESET + "\n");
        }

        String winnerName = determineWinner();
        List<Droid> winnerList = getWinningTeam();

        if (winnerList != null) {
            Interface.printWinner(winnerName, winnerList);
            try {
                writer.write(winnerName + " перемогла!\n");
                writer.close();
            } catch (IOException e) {
                System.err.println("Не вдалося записати в файл: " + e.getMessage());
            }
        } else {
            System.out.println(winnerName); // Нічия
        }
    }

    private Droid chooseAttacker(List<Droid> team) {
        Droid choosenDroid = null;
        while (choosenDroid == null) {
            System.out.println("Оберіть атакуючого з команди:");
            for (int i = 0; i < team.size(); i++) {
                if (team.get(i).isAlive()) {
                    // Використовуємо хелсбар
                    System.out.println((i + 1) + ". " + Interface.getHealthBar(team.get(i)));
                }
            }
            int index = scanner.nextInt() - 1;
            // Перевірка індексу
            if (index >= 0 && index < team.size()) {
                if (team.get(index).isAlive()) {
                    choosenDroid = team.get(index);
                } else {
                    System.out.println(ANSI_RED + "Ви не можете вибрати мертвого дроїда! Оберіть іншого." + ANSI_RESET);
                }
            } else {
                System.out.println(ANSI_RED + "Неправильний вибір." + ANSI_RESET);
            }
        }
        return choosenDroid;
    }

    private Droid chooseTarget(List<Droid> team) {
        Droid chosenDroid = null;
        while (chosenDroid == null) {
            System.out.println("Оберіть ціль для атаки:");
            for (int i = 0; i < team.size(); i++) {
                if (team.get(i).isAlive()) {
                    // Використовуємо хелсбар
                    System.out.println((i + 1) + ". " + Interface.getHealthBar(team.get(i)));
                }
            }
            int index = scanner.nextInt() - 1;
            // Перевірка індексу
            if (index >= 0 && index < team.size()) {
                if (team.get(index).isAlive()) {
                    chosenDroid = team.get(index);
                } else {
                    System.out.println(ANSI_RED + "Ви не можете вибрати мертвого дроїда! Оберіть іншого." + ANSI_RESET);
                }
            } else {
                System.out.println(ANSI_RED + "Неправильний вибір." + ANSI_RESET);
            }
        }
        return chosenDroid;
    }

    private boolean areTeamsAlive() {
        return team1.stream().anyMatch(Droid::isAlive) && team2.stream().anyMatch(Droid::isAlive);
    }

    private String determineWinner() {
        List<Droid> winningTeam = getWinningTeam();
        if (winningTeam != null) {
            return "Команда " + (winningTeam == team1 ? "1" : "2");
        } else {
            return "Нічия!";
        }
    }

    private List<Droid> getWinningTeam() {
        if (team1.stream().anyMatch(Droid::isAlive) && !team2.stream().anyMatch(Droid::isAlive)) {
            return team1;
        } else if (!team1.stream().anyMatch(Droid::isAlive) && team2.stream().anyMatch(Droid::isAlive)) {
            return team2;
        } else {
            return null;
        }
    }

    //
    // *** ОСЬ ВИПРАВЛЕННЯ (МЕТОД ПОВЕРНУТО) ***
    //
    private void applySpecialAbilities(List<Droid> team) {
        for (Droid droid : team) {
            if (droid.isMedic()) {
                healHalfTeam(team);
            } else if (droid.isSpy()) {
                // Виправлено 15 на 0.15
                increaseAvoidance(team, 0.15);
            } else if (droid.isGuardian()) {
                increaseAttackPower(team, 10);
                decreaseHealth(team, 16);
            }
        }
    }

    private void healHalfTeam(List<Droid> team) {
        int healCount = team.size() / 2;
        for (int i = 0; i < healCount; i++) {
            if (team.get(i).isAlive()) {
                int randHeal = (int)(Math.random() * 11);
                if (randHeal == 2 || randHeal == 9) {
                    team.get(i).setHealth(team.get(i).getHealth() + 20);
                    // Використовуємо візуалізатор
                    Interface.printHeal(team.get(i).getName(), 20);
                }
            }
        }
    }

    private void increaseAvoidance(List<Droid> team, double increment) {
        for (Droid droid : team) {
            droid.setAvoidance(Math.min(droid.getAvoidance() + increment, 1));
            System.out.println(ANSI_GREEN + "  " + droid.getName() + " отримав " + (increment * 100) + "% до ухилення!" + ANSI_RESET);
        }
    }

    private void increaseAttackPower(List<Droid> team, int increment) {
        for (Droid droid : team) {
            droid.setAttackDamage(droid.getAttackDamage() + increment);
            System.out.println(ANSI_RED + "  " + droid.getName() + " отримав " + increment + " до сили атаки!" + ANSI_RESET);
        }
    }

    private void decreaseHealth(List<Droid> team, int decrement) {
        for (Droid droid : team) {
            if (droid.isAlive()) {
                droid.setHealth(Math.max(0, droid.getHealth() - decrement));
                System.out.println(ANSI_YELLOW + "  " + droid.getName() + " втратив " + decrement + " HP! (Ефект Охоронця)" + ANSI_RESET);
            }
        }
    }

    private void processAttack(Droid attacker, Droid target, List<Droid> opposingTeam) {
        if (attacker.isAlive()) {
            int actualDamage = Math.max(0, attacker.getAttackDamage() - target.getArmor());

            boolean avoided = target.takeDamage(actualDamage);
            Interface.printAttack(attacker.getName(), target.getName(), actualDamage, avoided); // Візуалізація атаки

            if (!avoided) {
                System.out.println("  " + Interface.getHealthBar(target)); // Показуємо хелсбар цілі
            }

            if (!target.isAlive()) {
                Interface.printDeath(target.getName()); // Візуалізація смерті
            }

            try {
                // Лог залишаємо простим
                writer.write(attacker.getName() + " атакує " + target.getName() + " на " + actualDamage + " HP!\n");
                if (!target.isAlive()) {
                    writer.write(target.getName() + " був знищений!\n");
                }
            } catch (IOException e) {
                System.err.println("Не вдалося записати в файл: " + e.getMessage());
            }
        }
    }
}