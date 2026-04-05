
class Archer extends GameCharacter {
    public Archer(String name) {
        super(name, 120, 1);
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println(getName() + " shoots arrow!");
        target.takeDamage(18);
    }
}
