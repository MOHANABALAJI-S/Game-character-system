
class Warrior extends GameCharacter {
    public Warrior(String name) {
        super(name, 150, 1);
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println(getName() + " swings sword!");
        target.takeDamage(20);
    }
}
