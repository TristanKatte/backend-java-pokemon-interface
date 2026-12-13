import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("leafStorm", "solarBeam", "leechSeed", "leaveBlade");
    private final int leafCount = 50;

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "grass");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    // Grass is het sterkst tegen electric, dan fire, dan water, het zwakst tegen grass
    public void leafStorm(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with a leafStorm of " + leafCount + " leaves!");
        int damage;
        switch (enemy.getType()) {
            case "electric" -> damage = 40;
            case "fire" -> damage = 30;
            case "water" -> damage = 20;
            default -> damage = 10;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void solarBeam(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with solarBeam!");
        int damage;
        switch (enemy.getType()) {
            case "electric" -> damage = 50;
            case "fire" -> damage = 40;
            case "water" -> damage = 30;
            default -> damage = 20;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    // Speciaal: de aanvaller krijgt de hp die de vijand verliest
    public void leechSeed(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with leechSeed!");
        int damage;
        switch (enemy.getType()) {
            case "electric" -> damage = 30;
            case "fire" -> damage = 20;
            case "water" -> damage = 15;
            default -> damage = 5;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp and " + name.getName() + " gains " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        name.setHp(name.getHp() + damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
        System.out.println(name.getName() + " now has " + name.getHp() + " hp");
    }

    public void leaveBlade(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with leaveBlade!");
        int damage;
        switch (enemy.getType()) {
            case "electric" -> damage = 35;
            case "fire" -> damage = 25;
            case "water" -> damage = 15;
            default -> damage = 5;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}
