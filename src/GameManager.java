public class GameManager {
    public static void main(String[] args) {
        // Create Characters
        Character hero = new Character("Hero", 100, 20);
        Character goblin = new Character("Goblin", 50, 10);
        Character orc = new Character("Orc", 80, 15);

        // Create Potion
        Potion healingPotion = new Potion("Healing Potion", 30);

        // Display initial status
        hero.displayStatus();
        goblin.displayStatus();
        orc.displayStatus();

        // Game loop
        while (hero.isAlive() && (goblin.isAlive() || orc.isAlive())) {
            // Enemies attack Hero
            if (goblin.isAlive()) {
                goblin.attack(hero);
            }
            if (orc.isAlive()) {
                orc.attack(hero);
            }

            // Hero attacks if still alive
            if (hero.isAlive()) {
                if (goblin.isAlive()) {
                    hero.attack(goblin);
                } else if (orc.isAlive()) {
                    hero.attack(orc);
                }

                // Heal Hero if health < 50
                if (hero.getHealth() < 50) {
                    healingPotion.use(hero);
                }
            }

            // Show updated status
            hero.displayStatus();
            goblin.displayStatus();
            orc.displayStatus();
            System.out.println("--------------------------------");
        }

        // Final result
        if (hero.isAlive()) {
            System.out.println("Hero wins!");
        } else {
            System.out.println("Hero defeated!");
        }
    }
}

// Character class
class Character {
    private String name;
    private int attackPower;
    private boolean isAlive;
    protected int health;

    public Character(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.isAlive = true;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            health = 0;
            isAlive = false;
        }
    }

    public void attack(Character target) {
        System.out.println(name + " attacks " + target.getName() + " for " + attackPower + " damage!");
        target.takeDamage(attackPower);
    }

    public void displayStatus() {
        System.out.println(name + " | Health: " + health + " | Alive: " + isAlive);
    }
}

// Potion class
class Potion {
    private String name;
    private int healAmount;

    public Potion(String name, int healAmount) {
        this.name = name;
        this.healAmount = healAmount;
    }

    public void use(Character target) {
        if (target.isAlive()) {
            target.health += healAmount;
            System.out.println(name + " heals " + target.getName() + " for " + healAmount + " points!");
        }
    }
}
