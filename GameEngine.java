
public class GameEngine {
    public static void main(String[] args) {

        GameCharacter warrior = new Warrior("Thor");
        GameCharacter mage = new Mage("Merlin");
        GameCharacter archer = new Archer("Robin");

        warrior.attack(mage);
        mage.attack(archer);
        archer.attack(warrior);

        mage.heal(10);

        System.out.println("Warrior Health: " + warrior.getHealth());
        System.out.println("Mage Health: " + mage.getHealth());
        System.out.println("Archer Health: " + archer.getHealth());

        try {
            Weapon w = new Weapon("Invalid", -10);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
