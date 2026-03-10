import java.util.Random;

public class Airjordan extends Character {
    private final Random random = new Random();

    public Airjordan() {
        super("AirJordan", "Spiderman", 390, 250, 6);
    }

    @Override
    public void useSkill1(Character target) {
        if (!useMana(28)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Web Defense!");
        boostDefense(4);
        int damage = 40 + random.nextInt(11); 
        target.takeDamage(damage);
        heal(10);
        target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(38)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Clutch Shot!");
        boostDefense(1);
        int damage = 90 + random.nextInt(11); 
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(52)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Veteran's Instinct!");
        boostDefense(3);
        heal(15);
        System.out.println("Team defense boosted!");
        System.out.println(" VETERAN WISDOM ACTIVATED ");
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Web Defense (Defense +4 | Damage 40-50 | Heal 10)"; }
    @Override 
    public String getSkill2Name() { 
        return "Clutch Shot (Defense +1 | Damage 90-100)"; }
    @Override 
    public String getSkill3Name() { 
        return "Veteran's Instinct (Defense +3 | Heal 15)"; }
    @Override 
    public int getSkill1Mana() { 
        return 28; }
    @Override 
    public int getSkill2Mana() { 
        return 38; }
    @Override 
    public int getSkill3Mana() { 
        return 52; }

    @Override
    public String getBackstory() {
        return "Arwind Santos, nicknamed 'Spiderman' for his incredible wingspan and defensive prowess, is a 6'4\" forward who can guard any position. His veteran instincts and clutch gene make him reliable in crucial moments.";
    }
}