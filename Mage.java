
class Mage extends GameCharacter {
    public Mage(String name) {
        super(name, 100, 1);
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println(getName() + " casts fireball!");
        target.takeDamage(25);
    }
}
