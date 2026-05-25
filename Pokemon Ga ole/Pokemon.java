import java.util.Random;
import java.util.Scanner;


public class Pokemon implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    protected String name;
    protected String defenderType;
    protected String moveType;
    protected int hp;
    protected int attackPower;

    public Pokemon(String name, String defenderType, String moveType, int hp, int attackPower) {
        this.name = name;
        this.defenderType = defenderType;
        this.moveType = moveType;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    public void takeDamage(int damage) {
        this.hp = Math.max(this.hp - damage, 0);
    }

    public boolean isDefeated() {
        return hp <= 0;
    }

    public String getTypeEffectiveness(Pokemon opponent) {
        if ((this.moveType.equals("Fire") && opponent.defenderType.equals("Grass")) ||
            (this.moveType.equals("Water") && opponent.defenderType.equals("Fire")) ||
            (this.moveType.equals("Grass") && opponent.defenderType.equals("Water"))) {
            return "Super Effective";
        } else if (this.moveType.equals(opponent.defenderType)) {
            return "Not Very Effective";
        } else {
            return "Normal";
        }
    }

    public int getModifiedAttack(Pokemon opponent) {
        String effect = getTypeEffectiveness(opponent);
        switch (effect) {
            case "Super Effective":
                return attackPower * 2;
            case "Not Very Effective":
                return attackPower / 2;
            default:
                return attackPower;
        }
    }

    public void display() {
        System.out.println(name + " [HP: " + hp + ", Type: " + defenderType + ", Move: " + moveType + "]");
    }

    @Override
    public String toString() {
        return name + " [HP: " + hp + ", Type: " + defenderType + ", Move: " + moveType + "]";
    }

    public static void attemptCatch(Pokemon wild, Player player, Scanner sc) {
        System.out.print("Do you want to try to catch " + wild.name + "? (yes/no): ");
        sc.nextLine();
        String input = sc.nextLine().toLowerCase();

        if (input.equals("yes")) {
            Random rand = new Random();
            int hp = wild.getHp();
            int catchChance = (int)(((double)(100 - hp)) + 20); // Lower HP = better chance
            int roll = rand.nextInt(100) + 1;

            System.out.println("You throw a Pokéball...");
            if (roll <= catchChance) {
                System.out.println("You caught " + wild.name + "!");
                player.addPokemon(wild);
            } else {
                System.out.println(wild.name + " escaped!");
            }
        } else {
            System.out.println("You let " + wild.name + " go.");
        }
    }

    public String getName() {
        return name;
    }

    public String getMove() {
        return moveType;
    }

    public String getType() {
        return defenderType;
    }

    public int getHp() {
        return hp;
    }

    public int getattackPower() {
        return attackPower;
    }
}

