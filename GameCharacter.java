
abstract class GameCharacter {
    private String name;
    private int health;
    private int level;

    public GameCharacter(String name, int health, int level) {
        this.name = name;
        setHealth(health);
        this.level = level;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getLevel() { return level; }

    public void setHealth(int health) {
        if (health < 0) throw new IllegalArgumentException("Health cannot be negative!");
        this.health = health;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
        System.out.println(name + " took " + damage + " damage!");
    }

    public void heal(int amount) {
        health += amount;
        System.out.println(name + " healed " + amount + " HP!");
    }

    public abstract void attack(GameCharacter target);
}
