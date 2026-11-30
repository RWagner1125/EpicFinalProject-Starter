
/**
 * Raywag8025 - Week 3 Final Project
 * Hacker inherits from Character.
 */
public class Hacker extends Character {

    public Hacker(String name, int power) {
        super(name, power);
    }

    @Override
    public void useSpecialAbility() {
        System.out.println(getName()
                + " hacks into the enemy defense system!");
        System.out.println("Cyber Attack Power: " + getPower());
    }
}
