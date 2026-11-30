
/**
 * Raywag8025 - Week 3 Final Project
 * Warrior inherits from Character.
 */
public class Warrior extends Character {

    public Warrior(String name, int power) {
        super(name, power);
    }

    @Override
    public void useSpecialAbility() {
        System.out.println(getName()
                + " unleashes a powerful sword attack!");
        System.out.println("Attack Power: " + getPower());
    }
}
