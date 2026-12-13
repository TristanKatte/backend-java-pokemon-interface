import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("inferno", "pyroBall", "fireLash", "flameThrower");
    private final int flameTemperature = 1000;

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "fire");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    // Fire is het sterkst tegen grass, dan water, dan electric, het zwakst tegen fire
    public void inferno(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with inferno at " + flameTemperature + " degrees!");
        int damage;
        switch (enemy.getType()) {
            case "grass" -> damage = 50;
            case "water" -> damage = 40;
            case "electric" -> damage = 30;
            default -> damage = 20;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void pyroBall(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with pyroBall!");
        int damage;
        switch (enemy.getType()) {
            case "grass" -> damage = 40;
            case "water" -> damage = 30;
            case "electric" -> damage = 20;
            default -> damage = 10;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void fireLash(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with fireLash!");
        int damage;
        switch (enemy.getType()) {
            case "grass" -> damage = 35;
            case "water" -> damage = 25;
            case "electric" -> damage = 15;
            default -> damage = 5;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void flameThrower(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with flameThrower!");
        int damage;
        switch (enemy.getType()) {
            case "grass" -> damage = 45;
            case "water" -> damage = 35;
            case "electric" -> damage = 25;
            default -> damage = 15;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}
