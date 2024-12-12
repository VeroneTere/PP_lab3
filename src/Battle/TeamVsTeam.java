package Battle;

import Droids.*;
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

    public TeamVsTeam(List<Droid> team1, List<Droid> team2) {
        this.team1 = team1;
        this.team2 = team2;
        applySpecialAbilities(team1);
        applySpecialAbilities(team2);
        try {
            writer = new BufferedWriter(new FileWriter("Fight_logs.txt"));
        } catch (IOException e) {
            System.err.println("Не вдалося відкрити файл для запису: " + e.getMessage());
        }
    }

    public void startBattle() {
        boolean isTeam1Turn = Math.random() < 0.5;

        while (areTeamsAlive()) {
            if (isTeam1Turn) {
                Droid attacker = chooseAttacker(team1);
                Droid target = chooseTarget(team2);
                processAttack(attacker, target, team2);
            } else {
                Droid attacker = chooseAttacker(team2);
                Droid target = chooseTarget(team1);
                processAttack(attacker, target, team1);
            }

            isTeam1Turn = !isTeam1Turn;
        }

        String winnerMessage = determineWinner();
        System.out.println(winnerMessage);
        try {
            writer.write(winnerMessage + "\n");
            writer.close();
        } catch (IOException e) {
            System.err.println("Не вдалося записати в файл: " + e.getMessage());
        }
    }

    private Droid chooseAttacker(List<Droid> team) {
        Droid choosenDroid = null;
        while (choosenDroid == null) {
            System.out.println("Оберіть атакуючого з команди:");
            for (int i = 0; i < team.size(); i++) {
                if (team.get(i).isAlive()) {
                    System.out.println((i + 1) + ". " + team.get(i).getName() + " (HP: " + team.get(i).getHealth() + ")");
                }
            }
            int index = scanner.nextInt() - 1;
            if (team.get(index).isAlive()) {
                choosenDroid = team.get(index);
            } else {
                System.out.println("Ви не можете вибрати мертвого дроїда! Оберіть іншого.");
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
                    System.out.println((i + 1) + ". " + team.get(i).getName() + " (HP: " + team.get(i).getHealth() + ")");
                }
            }
            int index = scanner.nextInt() - 1;
            if (team.get(index).isAlive()) {
                chosenDroid = team.get(index);
            } else {
                System.out.println("Ви не можете вибрати мертвого дроїда! Оберіть іншого.");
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
            return "Команда " + (winningTeam == team1 ? "1" : "2") + " перемогла!";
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

    //додати декілька методів в дроїда, який буде вертати тру або фолс 
    private void applySpecialAbilities(List<Droid> team) {
        for (Droid droid : team) {
            if (droid.isMedic()) {
                healHalfTeam(team);
            } else if (droid.isSpy()) {
                increaseAvoidance(team, 15);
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
                    System.out.println(team.get(i).getName() + " зцілено на 20 HP!");
                }
            }
        }
    }

    private void increaseAvoidance(List<Droid> team, double increment) {
        for (Droid droid : team) {
            droid.setAvoidance(Math.min(droid.getAvoidance() + increment, 1));
            System.out.println(droid.getName() + " отримав " + increment + " до ухилення!");
        }
    }

    private void increaseAttackPower(List<Droid> team, int increment) {
        for (Droid droid : team) {
            droid.setAttackDamage(droid.getAttackDamage() + increment);
            System.out.println(droid.getName() + " отримав " + increment + " до сили атаки!");
        }
    }

    private void decreaseHealth(List<Droid> team, int decrement) {
        for (Droid droid : team) {
            if (droid.isAlive()) {
                droid.setHealth(Math.max(0, droid.getHealth() - decrement));
                System.out.println(droid.getName() + " втратив " + decrement + " HP!");
            }
        }
    }

    private void processAttack(Droid attacker, Droid target, List<Droid> opposingTeam) {
        if (attacker.isAlive()) {
            int actualDamage = Math.max(0, attacker.getAttackDamage() - target.getArmor());

            target.takeDamage(actualDamage);
            System.out.println(attacker.getName() + " атакує " + target.getName() + " на " + actualDamage + " HP!");

            if (!target.isAlive()) {
                System.out.println(target.getName() + " знищено!");
            }

            try {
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
