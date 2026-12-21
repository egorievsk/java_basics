public class Monster implements interfaceMonster {
    private final int AGE_MONSTER;

    public Monster() {
        this.AGE_MONSTER = 800;
        System.out.println("Monster constructor");
    }

    public Monster(int MonsterAge) {
        this.AGE_MONSTER = MonsterAge;
    }

    protected String getAgeMonster() {
        return (String) "Monster age: " + AGE_MONSTER;
    }

    protected String getMessage() {
        return "A monsters live " + getAgeMonster() + " years";
    }

    @Override
    public void wrhiteName() {
        System.out.println("Monster5");
    }
}
