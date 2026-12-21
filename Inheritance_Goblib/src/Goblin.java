public class Goblin extends Monster implements interfaceMonster,Dangerous{

    public Goblin() {
        super();
    }

    public Goblin(int ageGoblin) {
        super(ageGoblin);
    }

    @Override
    protected String getAgeMonster() {
        return super.getAgeMonster();
    }

    public Object clone() throws CloneNotSupportedException{
       Object goblin = (Goblin) super.clone();
       return goblin;
    }

    @Override
    protected String getMessage() {
        return "A " + getClass().getName() + " is lives " + getAgeMonster() + " years";
    }

    @Override
    public void wrhiteName() {
        System.out.println("Goblin");
    }
}
