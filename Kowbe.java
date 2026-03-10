import java.util.Random;

public class Kowbe extends Character {
    private boolean adrenalineRushActive = false;
    private final Random random = new Random();

    public Kowbe() {
        super("Kowbe", "The High Flyer", 370, 240, 3);
    }

    @Override
    public void useSkill1(Character target) {
        if (!useMana(26)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Sky Steal!");
        boostDefense(3);
        int baseDamage = 40 + random.nextInt(11); 
        int damage = adrenalineRushActive ? baseDamage + 40 : baseDamage;
        target.takeDamage(damage);
        heal(10);
        target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(38)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Gravity Dunk!");
        boostDefense(1);
        int baseDamage = 100 + random.nextInt(11); 
        int damage = adrenalineRushActive ? baseDamage + 40 : baseDamage;
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(52)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " activates Adrenaline Rush!");
        boostDefense(2);
        heal(15);
        adrenalineRushActive = true;
        System.out.println("All attacks now deal +40 bonus damage!");
        System.out.println(" ADRENALINE RUSH ACTIVATED ");
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Sky Steal (Defense +3 | Damage 40-50 | Heal 10)"; }
    @Override 
    public String getSkill2Name() { 
        return "Gravity Dunk (Defense +1 | Damage 100-110)"; }
    @Override 
    public String getSkill3Name() { 
        return "Adrenaline Rush (Defense +2 | Heal 15 | All Attacks +40)"; }
    @Override 
    public int getSkill1Mana() { 
        return 26; }
    @Override 
    public int getSkill2Mana() { 
        return 38; }
    @Override 
    public int getSkill3Mana() { 
        return 52; }

    @Override
    public String getBackstory() {
        return "Rhenz Abando, 'The High Flyer,' is a 6'2\" guard with supernatural athleticism. His vertical leap seems to defy the laws of physics, allowing him to soar above defenders for thunderous dunks.";
    }
}