package Menu;

import Battle.BattleSettings;
import Battle.DroidVsDroid;
import Battle.TeamVsTeam;
import Droids.*;
import Arena.Arena;
import Interface.Interface; // Імпортуємо візуалізатор

import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException; // Потрібно для обробки помилок
import java.util.List;
import java.util.Scanner;
import java.util.Random;

public class Menu {
    private List<Droid> droids = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();
    private List<String> battleLog = new ArrayList<>();
    private Arena currentArena;

    //Кольори
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_CYAN = "\u001B[36m";

    // Новий метод для ASCII Art
    private void showTitle() {
        // ... (Без змін)
    }

    // *** НОВИЙ БЕЗПЕЧНИЙ МЕТОД ДЛЯ ЗЧИТУВАННЯ ЧИСЕЛ ***
    private int readIntInput() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println(ANSI_RED + "Помилка: Будь ласка, введіть число." + ANSI_RESET);
                scanner.next(); // Очищуємо буфер сканера від неправильного введення
            }
        }
    }

    public void showMenu() throws IOException {
        showTitle(); // Показуємо заставку при старті
        while (true) {
            System.out.println(ANSI_CYAN + "\n Меню:" + ANSI_RESET);
            System.out.println(ANSI_GREEN + "1. Список дроїдів (детально)" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "2. Створити дроїда" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "3. Обрати арену" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "4. Запустити бій один на один" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "5. Запустити бій команда на команду" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "6. Читати про дроїдів" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "7. Читати про арени" + ANSI_RESET);
            System.out.println(ANSI_YELLOW + "8. Відтворити бій з файлу" + ANSI_RESET);
            System.out.println(ANSI_RED + "9. Вийти з програми" + ANSI_RESET);

            int choice = readIntInput(); // ВИПРАВЛЕНО
            switch (choice) {
                case 1 -> showDroids();
                case 2 -> createDroid();
                case 3 -> chooseArena();
                case 4 -> startFightDroidVsDroid();
                case 5 -> startTeamBattle();
                case 6 -> readAboutDroids();
                case 7 -> readAboutArenas();
                case 8 -> loadBattleFromFile();
                case 9 -> {
                    System.out.println(ANSI_RED + "Вихід..." + ANSI_RESET);
                    return;
                }
                default -> System.out.println(ANSI_RED + "Така опція відстуня." + ANSI_RESET);
            }
        }
    }

    // ... (showDroids, showDroidList без змін)

    private void showDroids() {
        if(droids.isEmpty()) {
            System.out.println(ANSI_RED + "Дроїди відстуні." + ANSI_RESET);
            return;
        }
        for (int i = 0; i < droids.size(); i++) {
            System.out.println(ANSI_YELLOW + "\nБоєць #" + (i + 1) + ANSI_RESET);
            Interface.printDroidInfo(droids.get(i));
        }
    }

    private void showDroidList() {
        if(droids.isEmpty()) {
            System.out.println(ANSI_RED + "Дроїди відстуні." + ANSI_RESET);
            return;
        }
        System.out.println(ANSI_CYAN + "Доступні бійці:" + ANSI_RESET);
        for (int i = 0; i < droids.size(); i++) {
            System.out.println((i + 1) + ". " + Interface.getHealthBar(droids.get(i)));
        }
    }


    private void startFightDroidVsDroid() {
        if (droids.size() < 2) {
            System.out.println(ANSI_RED + "Для битви потрібно щонаймнше 2 дроїди." + ANSI_RESET);
            return;
        }

        System.out.println("Виберіть дроїдів для битви серед доступних: ");
        showDroidList(); // Використовуємо короткий список

        System.out.print("Оберіть першого бійця (номер): ");
        int droid1Index = readIntInput() - 1; // ВИПРАВЛЕНО
        System.out.print("Оберіть другого бійця (номер): ");
        int droid2Index = readIntInput() - 1; // ВИПРАВЛЕНО

        // (Додати перевірку індексів)

        Droid droid1 = droids.get(droid1Index);
        Droid droid2 = droids.get(droid2Index);

        System.out.println("Виберіть арену для бою:");
        chooseArena(); // Обираємо арену

        if (currentArena == null) {
            System.out.println(ANSI_RED + "Арену не обрано! Повернення в меню." + ANSI_RESET);
            return;
        }

        DroidVsDroid battle = new DroidVsDroid(droid1, droid2, currentArena);
        battle.startBattle();
    }


    private void saveFightToFile(String battleLog) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Fight_logs.txt", true))) {
            writer.write(battleLog);
            writer.write("\n"); // Додаємо новий рядок для розділення боїв
        } catch (IOException e) {
            System.out.println(ANSI_RED + "Помилка збереження битви: " + e.getMessage() + ANSI_RESET);
        }
    }


    private void loadBattleFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("Fight_logs.txt"))) {
            String line;
            System.out.println("Повтор бою:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println(ANSI_RED + "Помилка зчитування бою: " + e.getMessage() + ANSI_RESET);
        }
    }

    private void createDroid() {
        System.out.println(ANSI_CYAN + "Виберіть тип дроїда:" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "1. Штурмовий дроїд" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "2. Медик дроїд" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "3. Шпигун дроїд" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "4. Танк дроїд" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "5. Захисник дроїд" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "6. Снайпер дроїд" + ANSI_RESET);


        int droidType = readIntInput(); // ВИПРАВЛЕНО
        System.out.println(ANSI_CYAN + "Дайте ім'я обраному бійцю: " + ANSI_RESET);
        String name = scanner.next();

        Droid newDroid;
        switch (droidType) {
            case 1 -> newDroid = new AssaultDroid(name);
            case 2 -> newDroid = new MedicDroid(name);
            case 3 -> newDroid = new SpyDroid(name);
            case 4 -> newDroid = new TankDroid(name);
            case 5 -> newDroid = new GuardianDroid(name);
            case 6 -> newDroid = new SniperDroid(name);
            default -> {
                System.out.println(ANSI_RED + "Неправильний тип дроїда." + ANSI_RESET);
                return;
            }
        }
        droids.add(newDroid);
        System.out.println(ANSI_GREEN + "Дроїд " + name + " успішно створено." + ANSI_RESET);
    }

    private void chooseArena() {
        List<Arena> arenas = new ArrayList<>();
        arenas.add(new Arena("Forest Arena", 0.2, 0.1)); // +20% до шансу ухилення, +10% до шкоди
        arenas.add(new Arena("Desert Arena", 0.05, 0.2)); // +5% до ухилення, +20% до шкоди
        arenas.add(new Arena("Ice Arena", 0.1, -0.1)); // +10% до ухилення, -10% до шкоди
        arenas.add(new Arena("Magnetic Field Arena", 0.15, 0)); // +15% до ухилення, без змін до шкоди
        arenas.add(new Arena("Volcano Arena", 0, 0.25)); // +25% до шкоди, без змін до ухилення

        // Вибір арени користувачем
        System.out.println(ANSI_CYAN + "Виберіть арену для битви:" + ANSI_RESET);
        for (int i = 0; i < arenas.size(); i++) {
            System.out.println((i + 1) + ". " + arenas.get(i).getName());
        }
        int choice = readIntInput() - 1; // ВИПРАВЛЕНО

        if (choice < 0 || choice >= arenas.size()) {
            System.out.println(ANSI_RED + "Неправильний вибір арени." + ANSI_RESET);
            return;
        }

        Arena selectedArena = arenas.get(choice);
        System.out.println(ANSI_GREEN + "Обрана арена: " + selectedArena.getName() + ANSI_RESET);

        // Створення BattleSettings і застосування модифікаторів арени до дроїдів
        BattleSettings battleSettings = new BattleSettings(selectedArena);
        for (Droid droid : droids) {
            battleSettings.applyModifiers(droid);
        }

        // Збереження вибраної арени
        currentArena = selectedArena;
    }


    private void startTeamBattle() {
        if (droids.size() < 4) { // Потрібно принаймні 4 для 2v2
            System.out.println(ANSI_RED + "Недостатньо дроїдів для командного бою (потрібно 4)." + ANSI_RESET);
            return;
        }

        System.out.println("Виберіть дроїдів для команди 1 (2 дроїда):");
        List<Droid> team1 = selectDroidsForTeam(2);

        System.out.println("Виберіть дроїдів для команди 2 (2 дроїда):");
        List<Droid> team2 = selectDroidsForTeam(2);

        // (Додати перевірку, щоб дроїди не повторювались)

        System.out.println("Виберіть арену для командного бою:");
        chooseArena();

        if (currentArena == null) {
            System.out.println(ANSI_RED + "Арену не обрано! Повернення в меню." + ANSI_RESET);
            return;
        }

        // застосування модифікаторів арени для команд
        BattleSettings settings = new BattleSettings(currentArena);
        team1.forEach(settings::applyModifiers);
        team2.forEach(settings::applyModifiers);

        TeamVsTeam teamBattle = new TeamVsTeam(team1, team2);
        teamBattle.startBattle();
    }

    private List<Droid> selectDroidsForTeam(int teamSize) {
        List<Droid> team = new ArrayList<>();
        System.out.println("Оберіть " + teamSize + " дроїда(ів):");

        for (int i = 0; i < teamSize; i++) {
            showDroidList(); // Використовуємо короткий список
            System.out.print("Вибір " + (i + 1) + ": ");
            int droidIndex = readIntInput() - 1; // ВИПРАВЛЕНО

            // (Додати перевірку індексу та чи дроїд вже не у команді)

            team.add(droids.get(droidIndex));
            System.out.println(ANSI_GREEN + droids.get(droidIndex).getName() + " додано до команди." + ANSI_RESET);
        }
        return team;
    }


    private void readAboutDroids() {
        System.out.println(ANSI_YELLOW + "Види дроїдів" + ANSI_RESET);
        System.out.println(ANSI_GREEN + "Штурмовий дроїд: " + ANSI_RESET);
        System.out.println("Швидкий та агресивний дроїд, \n" +
                "спеціалізується на швидких атаках і проривах оборони. \n" +
                "Має середні показники здоров'я і броні, \n" +
                "що робить його ефективним у ближньому бою.\n\n");
        System.out.println(ANSI_GREEN + "Танковий дроїд: " + ANSI_RESET);
        System.out.println("Важкоозброєний дроїд, призначений для захисту союзників. \n" +
                "Володіє високим рівнем броні та здоров'я, але меншим уроном, \n" +
                "що компенсується його здатністю витримувати значну кількість пошкоджень. \n\n");
        System.out.println(ANSI_GREEN + "Снайперський дроїд: " + ANSI_RESET);
        System.out.println("Спеціалізується на дальніх атаках, завдаючи значної шкоди здалеку. \n" +
                "Має низький рівень броні та здоров'я, \n" +
                "тому потребує дистанції від противника для ефективної дії. \n\n");
        System.out.println(ANSI_GREEN + "Медичний дроїд: " + ANSI_RESET);
        System.out.println("Підтримуючий дроїд, який може відновлювати здоров'я союзникам. \n" +
                "Має слабкий урон, середній рівень здоров'я і броні, \n" +
                "що дозволяє йому довше залишатися на полі бою. \n\n");
        System.out.println(ANSI_GREEN + "Дроїд-шпигун: " + ANSI_RESET);
        System.out.println("Спритний дроїд, призначений для розвідки і нанесення швидких ударів. \n" +
                "Має низький рівень здоров'я та броні, \n" +
                "але його складно вразити через високу маневреність. \n\n");
        System.out.println(ANSI_GREEN + "Дроїд-охоронець: " + ANSI_RESET);
        System.out.println("Має високу броню і здоров'я,  \n" +
                "що дозволяє йому ефективно захищати важливі цілі або союзників. Його атаки не дуже потужні,\n" +
                "але він може блокувати значну кількість вхідної шкоди. \n\n");

    }

    private void readAboutArenas() {
        System.out.println(ANSI_YELLOW + "Види арен" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "Forest Arena: " + ANSI_RESET);
        System.out.println("+20% до шансу ухилення, +10% до шкоди.\n\n");
        System.out.println(ANSI_CYAN + "Desert Arena: " + ANSI_RESET);
        System.out.println("+5% до ухилення, +20% до шкоди.\n\n");
        System.out.println(ANSI_CYAN + "Ice Arena: " + ANSI_RESET);
        System.out.println("+10% до ухилення, -10% до шкоди.\n\n");
        System.out.println(ANSI_CYAN + "Magnetic Field Arena: " + ANSI_RESET);
        System.out.println("+15% до ухилення, без змін до шкоди.\n\n");
        System.out.println(ANSI_CYAN + "Volcano Arena: " + ANSI_RESET);
        System.out.println("+25% до шкоди, без змін до ухилення.\n\n");
    }
}

