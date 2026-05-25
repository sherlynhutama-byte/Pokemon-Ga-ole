import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your player name: ");
        Player player = new Player(sc.nextLine());


        boolean running = true;
        while (running) {
            System.out.println("\n=== Pokémon Ga-Ole Main Menu ===");
            System.out.println("1. Battle and Catch Pokémon");
            System.out.println("2. View Caught Pokémon");
            System.out.println("3. Save Caught Pokémon");
            System.out.println("4. Load Caught Pokémon");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enable Double Rush mode? (yes/no): ");
                    boolean doubleRush = sc.nextLine().equalsIgnoreCase("yes");
                    System.out.println("\nCatch Time:");
                    Pokemon[] choices = new Pokemon[3];
                    for (int i = 0; i < 3; i++) {
                        choices[i] = Pokedex.generateRandomPokemon();
                        System.out.print((i + 1) + ". ");
                        choices[i].display();
                    }

                    System.out.print("Choose a Pokémon to catch (1-3): ");
                    int catchChoice = sc.nextInt();
                    if (catchChoice >= 1 && catchChoice <= 3) {
                        player.addPokemon(choices[catchChoice - 1]);
                        System.out.println("You caught " + choices[catchChoice - 1].getName() + "!");
                    } else {
                        System.out.println("Invalid choice. You missed your chance to catch a Pokémon.");
                    }

                    
                    startBattle(player, sc, doubleRush);
                    break;

                case 2:
                    System.out.println(player.getName() + "'s Pokémon Collection:");
                    player.displayCollection();
                    break;

                case 3:
                    saveCaughtPokemons(player, "caught_pokemon.dat");
                    break;

                case 4:
                    loadCaughtPokemons(player, "caught_pokemon.dat");
                    break;

                case 5:
                    System.out.println("Exiting game...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    public static void startBattle(Player player, Scanner sc, boolean doubleRush) {
        System.out.println("\nBattle Phase:");
        Pokemon wild1 = Pokedex.generateRandomPokemon();
        Pokemon wild2 = Pokedex.generateRandomPokemon();
        System.out.println("Wild Pokémon 1:");
        wild1.display();
        System.out.println("Wild Pokémon 2:");
        wild2.display();

        System.out.println(player.getName() + "'s Pokémon Collection:");
        player.displayCollection();

        Pokemon p1 = null;
        System.out.print("Choose your first Pokémon for battle (1): ");
        p1 = player.choosePokemon(sc.nextInt());
        if (p1 == null) {
            System.out.println("Invalid selection. Ending battle.");
            return;
        }

        Pokemon p2 = null;
        if (player.getCollectionSize() >= 2) {
            System.out.print("Choose your second Pokémon for battle (1-" + player.getCollectionSize() + "): ");
            p2 = player.choosePokemon(sc.nextInt());
        } else {
            System.out.println("You only have one Pokémon, so only one battle will be played.");
        }

        int score = 0;

        System.out.println("\nBattle 1: " + p1.getName() + " vs " + wild1.getName());
        while (!p1.isDefeated() && !wild1.isDefeated()) {
            int damage = p1.getModifiedAttack(wild1);
            wild1.takeDamage(damage);
            System.out.println(p1.getName() + " attacks for " + damage + " damage!");

            if (wild1.isDefeated()) {
                System.out.println("Wild Pokémon defeated!");
                score += 100;
                Pokemon.attemptCatch(wild1, player, sc);
                break;
            }

            int counter = wild1.getModifiedAttack(p1);
            p1.takeDamage(counter);
            System.out.println("Wild Pokémon attacks back for " + counter + " damage!");
        }

        if (p2 != null && (!doubleRush || !wild2.isDefeated())) {
            System.out.println("\nBattle 2: " + p2.getName() + " vs " + wild2.getName());
            while (!p2.isDefeated() && !wild2.isDefeated()) {
                int damage = p2.getModifiedAttack(wild2);
                wild2.takeDamage(damage);
                System.out.println(p2.getName() + " attacks for " + damage + " damage!");

                if (wild2.isDefeated()) {
                    System.out.println("Wild Pokémon defeated!");
                    score += 100;
                    Pokemon.attemptCatch(wild2, player, sc);
                    break;
                }

                int counter = wild2.getModifiedAttack(p2);
                p2.takeDamage(counter);
                System.out.println("Wild Pokémon attacks back for " + counter + " damage!");
            }
        }

        System.out.println("Your score: " + score);
        ScoreManager.saveScore(player.getName(), score);
        ScoreManager.showTopScores();
    }

    public static void saveCaughtPokemons(Player player, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            List<Pokemon> pokemonList = new ArrayList<>();
            for (int i = 1; i <= player.getCollectionSize(); i++) {
                Pokemon p = player.choosePokemon(i);
                if (p != null) {
                    pokemonList.add(p);
                }
            }
            out.writeObject(pokemonList);
            System.out.println("Pokémon saved successfully.");
        } catch (IOException e) {
            System.out.println("Failed to save Pokémon: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadCaughtPokemons(Player player, String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            List<Pokemon> pokemonList = (List<Pokemon>) in.readObject();
            for (Pokemon p : pokemonList) {
                player.addPokemon(p);
            }
            System.out.println("Pokémon loaded successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Failed to load Pokémon: " + e.getMessage());
        }
    }
}
