public abstract class Pokemon {

    // 5 velden die nooit veranderen (final) + 1 veld dat wel verandert (hp)
    private final String name;
    private final int level;
    private final String food;
    private final String sound;
    private final String type;
    private int hp;

    public Pokemon(String name, int level, int hp, String food, String sound, String type) {
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.food = food;
        this.sound = sound;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHp() {
        return hp;
    }

    public String getFood() {
        return food;
    }

    public String getSound() {
        return sound;
    }

    public String getType() {
        return type;
    }

    // Alleen hp heeft een setter: de andere velden zijn final
    public void setHp(int hp) {
        this.hp = hp;
    }
}
