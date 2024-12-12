package Arena;

public class Arena {
    private String name;
    private double avoidanceModifier;
    private double damageModifier;

    public Arena(String name, double avoidanceModifier, double damageModifier) {
        this.name = name;
        this.avoidanceModifier = avoidanceModifier;
        this.damageModifier = damageModifier;
    }

    public String getName() {
        return name;
    }

    public double getAvoidanceModifier() {
        return avoidanceModifier;
    }

    public double getDamageModifier() {
        return damageModifier;
    }
}
