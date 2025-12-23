import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon {

    private final String type = "water";
    private final List<String> attacks = new ArrayList<>(
            Arrays.asList("surf", "hydropump", "hydrocanon", "raindance")
    );

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    void surf(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Surf");
        switch (enemy.getType()){
            case "fire":
                System.out.println(("Surf deals 80 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 80);
                break;
            case "electric":
                System.out.println("Surf deals 60 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 60);
                break;
            case "grass":
                System.out.println(("Surf deals 40 damage"));
                enemy.setHp(enemy.getHp() - 40);
                break;
            default:
                System.out.println("Surf deals 20 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 20);
        }
    }

    void hydroPump(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Hydro Pump");
        switch (enemy.getType()){
            case "fire":
                System.out.println(("Hydro Pump deals 90 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 90);
                break;
            case "electric":
                System.out.println("Hydro Pump deals 70 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 70);
                break;
            case "grass":
                System.out.println(("Hydro Pump deals 50 damage"));
                enemy.setHp(enemy.getHp() - 50);
                break;
            default:
                System.out.println("Hydro Pump deals 30 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 30);
        }
    }

    void hydroCanon(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Hydro Cannon");
        switch (enemy.getType()){
            case "fire":
                System.out.println(("Hydro Cannon deals 110 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 110);
                break;
            case "electric":
                System.out.println("Hydro Cannon deals 90 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 90);
                break;
            case "grass":
                System.out.println(("Hydro Cannon deals 70 damage"));
                enemy.setHp(enemy.getHp() - 70);
                break;
            default:
                System.out.println("Hydro Cannon deals 50 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 50);
        }
    }

    void rainDance(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Rain Dance");
        switch (enemy.getType()){
            case "fire":
                System.out.println(("Rain Dance deals 130 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 130);
                break;
            case "electric":
                System.out.println("Rain Dance has no effect on " + enemy.getName());
                break;
            case "grass":
                System.out.println(("Rain Dance heals " + enemy.getName() + " for 50 health"));
                enemy.setHp(enemy.getHp() + 50);
                break;
            default:
                System.out.println("Rain Dance deals 50 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 50);
        }
    }
}
