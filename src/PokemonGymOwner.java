import java.util.List;

// Een gymleider IS een trainer, met een stad erbij
public class PokemonGymOwner extends PokemonTrainer {

    private String town;

    public PokemonGymOwner(String name, String town, List<Pokemon> pokemons) {
        super(name, pokemons);
        this.town = town;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }
}
