
class Weapon {
    private String name;
    private int damage;

    public Weapon(String name, int damage) {
        if (damage <= 0) throw new IllegalArgumentException("Damage must be positive!");
        this.name = name;
        this.damage = damage;
    }

    public String getName() { return name; }
    public int getDamage() { return damage; }
}
