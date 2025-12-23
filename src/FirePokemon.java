import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon {

    private final String type = "fire";
    private final List<String> attacks = new ArrayList<>(
            Arrays.asList("firelash", "flamethrower", "pyroball", "inferno")
    );

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    public List<String> getAttacks() {
        return attacks;
    }

    void fireLash(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Fire Lash");
        switch (enemy.getType()){
            case "grass":
                System.out.println(("Fire Lash deals 80 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 80);
                break;
                case "water":
                    System.out.println("Fire lash deals 60 damage, it's pretty effective");
                    enemy.setHp(enemy.getHp() - 60);
                    break;
                    case "electric":
                        System.out.println(("Fire lash deals 40 damage"));
                        enemy.setHp(enemy.getHp() - 40);
                        break;
            default:
                System.out.println("Fire lash deals 20 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 20);
        }
    }

    void flameThrower(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Flamethrower");
        switch (enemy.getType()){
            case "grass":
                System.out.println(("Flamethrower deals 90 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 90);
                break;
            case "water":
                System.out.println("Flamethrower deals 70 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 70);
                break;
            case "electric":
                System.out.println(("Flamethrower deals 50 damage"));
                enemy.setHp(enemy.getHp() - 50);
                break;
            default:
                System.out.println("Flamethrower deals 30 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 30);
        }
    }

    void pyroBall(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Pyroball");
        switch (enemy.getType()){
            case "grass":
                System.out.println(("Pyroball deals 100 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 100);
                break;
            case "water":
                System.out.println("Pyroball deals 80 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 80);
                break;
            case "electric":
                System.out.println(("Pyroball deals 60 damage"));
                enemy.setHp(enemy.getHp() - 60);
                break;
            default:
                System.out.println("Pyroball deals 40 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 40);
        }
    }

    void inferno(Pokemon name, Pokemon enemy){
        System.out.println(this.getName() + " attacks " + enemy.getName() + " with Inferno");
        switch (enemy.getType()){
            case "grass":
                System.out.println(("Inferno deals 110 damage, it's super effective!"));
                enemy.setHp(enemy.getHp() - 110);
                break;
            case "water":
                System.out.println("Inferno deals 90 damage, it's pretty effective");
                enemy.setHp(enemy.getHp() - 90);
                break;
            case "electric":
                System.out.println(("Inferno deals 70 damage"));
                enemy.setHp(enemy.getHp() - 70);
                break;
            default:
                System.out.println("Inferno deals 50 damage, it's not very effective");
                enemy.setHp(enemy.getHp() - 50);
        }
    }

    
}
