package Droids;

import java.util.List;

public abstract class Droid {

    private String name;
    private int health;
    private int maxHealth; // Додано максимальне здоров'я
    private int armor;
    private int attackDamage;
    private double avoidance;

    //Конструктор
    public Droid(String name, int health, int armor, int attackDamage, double avoidance) {
        this.name = name;
        this.health = health;
        this.maxHealth = health; // Ініціалізуємо maxHealth
        this.armor = armor;
        this.attackDamage = attackDamage;
        this.avoidance = avoidance;
    }

    //Гетери і сетери
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    // Оновлено setHealth для врахування maxHealth
    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > this.maxHealth) {
            this.health = this.maxHealth;
        } else {
            this.health = health;
        }
    }

    // Додано геттер для maxHealth
    public int getMaxHealth() {
        return maxHealth;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getAttackDamage() {
        return attackDamage;
    }

    public void setAttackDamage(int attackDamage) {
        if (attackDamage < 0) {
            throw new IllegalArgumentException("Не можна задати від'ємну силу дроїда");
        }
        this.attackDamage = attackDamage;
    }

    public double getAvoidance() {
        return avoidance;
    }

    public void setAvoidance(double avoidance) {
        if(avoidance < 0 || avoidance > 1) {
            throw new IllegalArgumentException("Шанс ухилення має бути між 0 та 1.");
        }
        this.avoidance = avoidance;
    }

    public boolean isMedic() {
        return false;
    }

    public boolean isSpy() {
        return false;
    }

    public boolean isGuardian() {
        return false;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public int attack() {
        int randomAttackDamage = (int) (attackDamage * (Math.random() * 0.3 + 0.7));
        return randomAttackDamage;
    }

    public boolean takeDamage(int damage) {
        double randomValue = Math.random();

        if (randomValue < avoidance) {
            // System.out.println(getName() + " ухилився від атаки!"); // Прибираємо вивід
            return true; // true = ухилився
        }

        int reducedDamage = Math.max(0, damage);
        health -= reducedDamage;
        // System.out.println(getName() + " отримав " + reducedDamage + " шкоди!"); // Прибираємо вивід

        if (health < 0) {
            health = 0;
        }

        return false; // Повертаємо false, якщо дроїд отримав шкоду
    }

}