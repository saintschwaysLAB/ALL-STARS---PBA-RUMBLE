import java.util.Random;

public class Luca extends Character {
    private boolean beastModeActive = false;
    private final Random random = new Random();

    public Luca() {
        super("Luca", "The Beast", 410, 220, 4);
    }

    @Override
    public void useSkill1(Character target) {
        if (!useMana(22)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Hustle Steal!");
        boostDefense(2);
        int baseDamage = 45 + random.nextInt(11); 
        int damage = beastModeActive ? baseDamage + 35 : baseDamage;
        target.takeDamage(damage);
        heal(12);
        target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(32)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Relentless Drive!");
        boostDefense(1);
        heal(15);
        int baseDamage = 75 + random.nextInt(11); 
        int damage = beastModeActive ? baseDamage + 35 : baseDamage;
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(55)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " activates Beast Mode!");
        boostDefense(3);
        heal(18);
        beastModeActive = true;
        System.out.println("All attacks now deal +35 bonus damage!");
        System.out.println(" BEAST MODE ACTIVATED ");
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Hustle Steal (Defense +2 | Damage 45-55 | Heal 12)"; }
    @Override 
    public String getSkill2Name() { 
        return "Relentless Drive (Defense +1 | Damage 75-85 | Heal 15)"; }
    @Override 
    public String getSkill3Name() { 
        return "Beast Mode (Defense +3 | Heal 18 | All Attacks +35)"; }
    @Override 
    public int getSkill1Mana() { 
        return 22; }
    @Override 
    public int getSkill2Mana() { 
        return 32; }
    @Override 
    public int getSkill3Mana() { 
        return 55; }

    @Override
    public String getBackstory() {
        return "Luca, 'The Beast,' is a 6'2\" forward known for his relentless energy and aggressive playing style. His hustle and determination earned him the nickname that strikes fear in opponents.";
    }
}