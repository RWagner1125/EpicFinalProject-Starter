/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class Player {

    private String name;
    private int level;
    private GameMode gameMode;
    private int health;
    private int energy;
    private int experience;
    private int missionsCompleted;


    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public Player(String name) {
        this.name = name;
        this.level = 1;
        this.gameMode = null;
        this.health = 100;
        this.energy = 50;
        this.experience = 0;
        this.missionsCompleted = 0;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }
    public int getHealth() {
        return health;
    }

    public int getEnergy() {
        return energy;
    }

    // Week 4 - Get current experience.
    public int getExperience() {
        return experience;
    }

    // Get the number of completed missions.
    public int getMissionsCompleted() {
        return missionsCompleted;
    }

    // Check whether the player can start a mission.
    public boolean canStartMission() {
        return health > 15 && energy >= 10;
    }

    // Spend energy on a mission.
    public void spendEnergy(int amount) {
        if (amount > 0 && amount <= energy) {
            energy -= amount;
        }
    }

    // Apply damage without allowing negative health.
    public void takeDamage(int damage) {
        if (damage > 0) {
            health = Math.max(0, health - damage);
        }
    }

    // Award experience and handle leveling up.
    public void gainExperience(int amount) {
        if (amount <= 0) {
            return;
        }

        experience += amount;

        while (experience >= 100) {
            experience -= 100;
            level++;

            System.out.println("LEVEL UP!");
            System.out.println("You reached level " + level + "!");
        }
    }

    // Record a successful mission.
    public void completeMission() {
        missionsCompleted++;
    }

}
