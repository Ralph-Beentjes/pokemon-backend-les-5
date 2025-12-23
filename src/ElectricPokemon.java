import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {

    private final String type = "electric";
    private final List<String> attacks = new ArrayList<>(
            Arrays.asList("thunderpunch", "electroball", "thunder", "volttackle")
    );

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    void thunderPunch(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Thunder Punch");
        switch (enemy.getType()){
            case "water":
                System.out.println(("Thunder Punch deals 80 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 80);
                break;
            case "grass":
                System.out.println("Thunder Punch deals 60 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 60);
                break;
            case "fire":
                System.out.println(("Thunder Punch deals 40 damage"));
                enemy.setHp(enemy.getHp() - 40);
                break;
            default:
                System.out.println("Thunder Punch deals 20 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 20);
        }
    }

    void electroBall(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Electro Ball");
        switch (enemy.getType()){
            case "water":
                System.out.println(("Electro Ball deals 90 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 90);
                break;
            case "grass":
                System.out.println("Electro Ball deals 70 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 70);
                break;
            case "fire":
                System.out.println(("Electro Ball deals 50 damage"));
                enemy.setHp(enemy.getHp() - 50);
                break;
            default:
                System.out.println("Electro Ball deals 30 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 30);
        }
    }

    void thunder(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Thunder");
        switch (enemy.getType()){
            case "water":
                System.out.println(("Thunder deals 100 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 100);
                break;
            case "grass":
                System.out.println("Thunder deals 80 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 80);
                break;
            case "fire":
                System.out.println(("Thunder deals 60 damage"));
                enemy.setHp(enemy.getHp() - 60);
                break;
            default:
                System.out.println("Thunder deals 40 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 40);
        }
    }

    void voltTackle(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Volt Tackle");
        switch (enemy.getType()){
            case "water":
                System.out.println(("Volt Tackle deals 110 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 100);
                break;
            case "grass":
                System.out.println("Volt Tackle deals 90 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 90);
                break;
            case "fire":
                System.out.println(("Volt Tackle deals 70 damage"));
                enemy.setHp(enemy.getHp() - 70);
                break;
            default:
                System.out.println("Volt Tackle deals 50 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 50);
        }
    }
}
