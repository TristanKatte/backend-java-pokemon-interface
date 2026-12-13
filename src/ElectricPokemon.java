import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {

    private final List<String> attacks = Arrays.asList("thunderPunch", "electroBall", "thunder", "voltTackle");
    private final int voltage = 10000;

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound, "electric");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    // Electric is het sterkst tegen water, dan grass, dan fire, het zwakst tegen electric
    public void thunderPunch(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with thunderPunch!");
        int damage;
        switch (enemy.getType()) {
            case "water" -> damage = 40;
            case "grass" -> damage = 30;
            case "fire" -> damage = 20;
            default -> damage = 10;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void electroBall(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with electroBall!");
        int damage;
        switch (enemy.getType()) {
            case "water" -> damage = 35;
            case "grass" -> damage = 25;
            case "fire" -> damage = 15;
            default -> damage = 5;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    // Speciaal: een electric vijand krijgt er juist hp bij
    public void thunder(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with thunder of " + voltage + " volt!");
        switch (enemy.getType()) {
            case "electric" -> {
                System.out.println("The thunder charges " + enemy.getName() + "! It gains 20 hp");
                enemy.setHp(enemy.getHp() + 20);
            }
            case "water" -> {
                System.out.println(enemy.getName() + " loses 50 hp");
                enemy.setHp(enemy.getHp() - 50);
            }
            case "grass" -> {
                System.out.println(enemy.getName() + " loses 40 hp");
                enemy.setHp(enemy.getHp() - 40);
            }
            default -> {
                System.out.println(enemy.getName() + " loses 30 hp");
                enemy.setHp(enemy.getHp() - 30);
            }
        }
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }

    public void voltTackle(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with voltTackle!");
        int damage;
        switch (enemy.getType()) {
            case "water" -> damage = 45;
            case "grass" -> damage = 35;
            case "fire" -> damage = 25;
            default -> damage = 15;
        }
        System.out.println(enemy.getName() + " loses " + damage + " hp");
        enemy.setHp(enemy.getHp() - damage);
        System.out.println(enemy.getName() + " has " + enemy.getHp() + " hp left");
    }
}
