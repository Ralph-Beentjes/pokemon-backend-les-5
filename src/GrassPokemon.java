import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon {

    private final String type = "grass";
    private final List<String> attacks = new ArrayList<>(
            Arrays.asList("leaveblade", "leechseed", "leafstorm", "solarbeam")
    );

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void leaveBlade(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Leaf Blade");
        switch (enemy.getType()){
            case "electric":
                System.out.println(("Leaf Blade deals 80 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 80);
                break;
            case "fire":
                System.out.println("Leaf Blade deals 60 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 60);
                break;
            case "water":
                System.out.println(("Leaf Blade deals 40 damage"));
                enemy.setHp(enemy.getHp() - 40);
                break;
            default:
                System.out.println("Leaf Blade deals 20 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 20);
        }
    }

    public void leechSeed(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Leech Seed");
        switch (enemy.getType()){
            case "electric":
                System.out.println(("Leech Seed leaches 60 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 60);
                this.setHp(this.getHp() + 60);
                break;
            case "fire":
                System.out.println("Leech Seed deals 50 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 50);
                this.setHp(this.getHp() + 50);
                break;
            case "water":
                System.out.println(("Leech Seed deals 30 damage"));
                enemy.setHp(enemy.getHp() - 30);
                this.setHp(this.getHp() + 30);
                break;
            default:
                System.out.println("Leech Seed deals 10 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 10);
                this.setHp(this.getHp() + 10);
        }
    }

    public void leafStorm(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Leaf Storm");
        switch (enemy.getType()){
            case "electric":
                System.out.println(("Leaf Storm deals 100 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 100);
                break;
            case "fire":
                System.out.println("Leaf Storm deals 80 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 80);
                break;
            case "water":
                System.out.println(("Leaf Storm deals 60 damage"));
                enemy.setHp(enemy.getHp() - 60);
                break;
            default:
                System.out.println("Leaf Storm deals 40 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 40);
        }
    }

    public void solarBeam(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Solar Beam");
        switch (enemy.getType()){
            case "electric":
                System.out.println(("Solar Beam deals 120 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 120);
                break;
            case "fire":
                System.out.println("Solar Beam deals 100 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 100);
                break;
            case "water":
                System.out.println(("Solar Beam deals 70 damage"));
                enemy.setHp(enemy.getHp() - 70);
                break;
            default:
                System.out.println("Solar Beam deals 50 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 50);
        }
    }

}
