import java.util.ArrayList;

public class Player {
    private String name;
    private ArrayList<Pokemon> collection;

    public Player(String name) {
        this.name = name;
        this.collection = new ArrayList<>();
    }

    public void addPokemon(Pokemon p) {
        if (collection.size() < 6) {
            collection.add(p);
        } else {
            System.out.println("You already have 6 Pokémon!");
        }
    }

    public void displayCollection() {
        for (int i = 0; i < collection.size(); i++) {
            System.out.print((i + 1) + ": ");
            collection.get(i).display();
        }
    }

    public Pokemon choosePokemon(int index) {
        if (index >= 1 && index <= collection.size()) {
            return collection.get(index - 1);
        } else {
            return null;
        }
    }

    public String getName() {
        return name;
    }

    public int getCollectionSize() {
        return collection.size();
    }
}
