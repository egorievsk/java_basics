import java.net.InterfaceAddress;

public class Main {
    public static void main(String[] args) {

        Goblin goblin = new Goblin(600);
        goblin.wrhiteName();
        Monster monster = new Monster();
        monster.wrhiteName();
        System.out.println(monster.getNameInterface());
        Golum golum = new Golum(600);
        System.out.println(golum.getAgeMonster());

    }
}

abstract class Glob{


}

class Golum extends Monster {

    Golum(int ageGolum) {
        super(ageGolum);
    }

}