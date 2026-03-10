import java.util.Random;

public class Wembymama extends Character {
    private boolean supernovaActive = false;
    private final Random random = new Random();

    public Wembymama() {
        super("Wembymama", "The Scoring Machine", 370, 270, 2);
    }

    @Override
    public void useSkill1(Character target) {
        if (!useMana(26)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Crossover Burst!");
        System.out.println(" Carlos' Crossover ");
        boostDefense(1);
        int baseDamage = 50 + random.nextInt(11); 
        int damage = supernovaActive ? baseDamage + 80 : baseDamage;
        target.takeDamage(damage);
        heal(10);
        target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(38)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Instant Heat!");
        boostDefense(1);
        int baseDamage = 95 + random.nextInt(11); 
        int damage = supernovaActive ? baseDamage + 80 : baseDamage;
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(60)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " activates Supernova Mode!");
        boostDefense(2);
        supernovaActive = true;
        System.out.println("Every attack now deals +80 bonus damage!");
        System.out.println(" SUPERNOVA MODE ACTIVATED ");
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Crossover Burst (Defense +1 | Damage 50-60 | Heal 10)"; }
    @Override 
    public String getSkill2Name() { 
        return "Instant Heat (Defense +1 | Damage 95-105)"; }
    @Override 
    public String getSkill3Name() { 
        return "Supernova Mode (Defense +2 | All Attacks +80)"; }
    @Override 
    public int getSkill1Mana() { 
        return 26; }
    @Override 
    public int getSkill2Mana() { 
        return 38; }
    @Override 
    public int getSkill3Mana() { 
        return 60; }

    @Override
    public String getBackstory() {
        return "Jordan Clarkson, 'The Scoring Machine,' is a 6'4\" NBA guard who represents the Philippines with pride. His explosive scoring ability and deep range make him virtually unguardable when he gets hot.";
    }
}