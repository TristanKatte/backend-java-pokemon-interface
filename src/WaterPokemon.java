import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("surf", "hydroPump", "hydroCanon", "rainDance");
    private final int waterPressure = 80;

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "water");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    // Water is het sterkst tegen fire, dan electric, dan grass, het zwakst tegen water
    public void surf(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with surf!");
        int damage;
        switch (enemy.getType()) {
            case "fire" -> damage = 40;
            case "electric" -> damage = 30;
            case "grass" -> damage = 20;
            default -> damage = 10;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void hydroPump(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with hydroPump at " + waterPressure + " bar!");
        int damage;
        switch (enemy.getType()) {
            case "fire" -> damage = 50;
            case "electric" -> damage = 40;
            case "grass" -> damage = 30;
            default -> damage = 20;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void hydroCanon(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with hydroCanon!");
        int damage;
        switch (enemy.getType()) {
            case "fire" -> damage = 45;
            case "electric" -> damage = 35;
            case "grass" -> damage = 25;
            default -> damage = 15;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    // Speciaal: geen effect op electric, en grass krijgt er juist hp bij
    public void rainDance(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with rainDance!");
        switch (enemy.getType()) {
            case "electric" -> System.out.println("rainDance has no effect on " + enemy.getName());
            case "grass" -> {
                System.out.println("The rain makes " + enemy.getName() + " stronger! It gains 20 hp");
                enemy.setHp(enemy.getHp() + 20);
            }
            case "fire" -> {
                System.out.println(enemy.getName() + " loses 30 hp");
                enemy.setHp(enemy.getHp() - 30);
            }
            default -> {
                System.out.println(enemy.getName() + " loses 10 hp");
                enemy.setHp(enemy.getHp() - 10);
            }
        }
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}
