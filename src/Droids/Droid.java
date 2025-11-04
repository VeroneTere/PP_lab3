package Droids;

import java.util.List;

public abstract class Droid {

    private String name;
    private int health;
    private int maxHealth;
    private int armor; //броня
    private int attackDamage;
    private double avoidance;// ухилення


    public Droid(String name, int health, int armor, int attackDamage, double avoidance) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.armor = armor;
        this.attackDamage = attackDamage;
        this.avoidance = avoidance;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > this.maxHealth) {
            this.health = this.maxHealth;
        } else {
            this.health = health;
        }
    }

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
            return true;
        }

        int reducedDamage = Math.max(0, damage);
        health -= reducedDamage;

        if (health < 0) {
            health = 0;
        }

        return false;
    }

}