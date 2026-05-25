import java.util.Random;

public class Pokedex {
    private static final Pokemon[] predefPokemon = {
        new Pokemon("Charmander", "Fire", "Fire", 60, 15),
        new Pokemon("Bulbasaur", "Grass", "Grass", 65, 13),
        new Pokemon("Squirtle", "Water", "Water", 70, 12),
        new Pokemon("Pikachu", "Electric", "Electric", 55, 16),
        new Pokemon("Oddish", "Grass", "Poison", 65, 12),
        new Pokemon("Growlithe", "Fire", "Fire", 70, 14)
    };

    public static Pokemon generateRandomPokemon() {
        Random rand = new Random();
        int index = rand.nextInt(predefPokemon.length);
        Pokemon base = predefPokemon[index];

        
        return new Pokemon(
            base.getName(),
            base.getType(),
            base.getMove(),
            base.getHp(),
            base.getattackPower()
        );
    }
}

