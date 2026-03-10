import java.util.Random;

public class Lebrony extends Character {
    private boolean legendModeActive = false;
    private final Random random = new Random();

    public Lebrony() {
        super("Lebrony", "The Visionary", 390, 260, 4);
    }

    @Override
    public void useSkill1(Character target) {
        if (!useMana(28)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Court Vision!");
        boostDefense(2);
        int baseDamage = 45 + random.nextInt(11); 
        int damage = legendModeActive ? baseDamage + 30 : baseDamage;
        target.takeDamage(damage);
        heal(10);
        target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(35)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Hybrid Attack!");
        boostDefense(3);
        heal(15);
        int baseDamage = 65 + random.nextInt(11); 
        int damage = legendModeActive ? baseDamage + 30 : baseDamage;
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(58)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " unlocks Future Legend!");
        boostDefense(4);
        heal(18);
        legendModeActive = true;
        System.out.println("All attacks now deal +30 bonus damage!");
        System.out.println(" FUTURE LEGEND ACTIVATED ");
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Court Vision (Defense +2 | Damage 45-55 | Heal 10)"; }
    @Override 
    public String getSkill2Name() { 
        return "Hybrid Attack (Defense +3 | Damage 65-75 | Heal 15)"; }
    @Override 
    public String getSkill3Name() { 
        return "Future Legend (Defense +4 | Heal 18 | All Attacks +30)"; }
    @Override 
    public int getSkill1Mana() { 
        return 28; }
    @Override 
    public int getSkill2Mana() { 
        return 35; }
    @Override 
    public int getSkill3Mana() { 
        return 58; }

    @Override
    public String getBackstory() {
        return "Kevin Quiambao, 'The Visionary,' is a 6'7\" forward with an incredibly high basketball IQ and versatile skill set. Still young in his career, Kevin plays with the poise of a veteran.";
    }
}