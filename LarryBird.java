import java.util.Random;

public class LarryBird extends Character {
    private boolean iceControlActive = false;
    private final Random random = new Random();

    public LarryBird() {
        super("Larry Bird", "The Ice General", 410, 250, 6);
    }

    @Override
    public void useSkill1(Character target) {
        if (!useMana(26)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Steady Guard!");
        boostDefense(4);
        int baseDamage = 35 + random.nextInt(11); 
        int damage = iceControlActive ? baseDamage + 25 : baseDamage;
        target.takeDamage(damage);
        heal(10);
        target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(35)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Calm Strike!");
        System.out.println(" Ken's Killshot ");
        boostDefense(1);
        int baseDamage = 80 + random.nextInt(11); 
        int damage = iceControlActive ? baseDamage + 25 : baseDamage;
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(55)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " activates Ice Control!");
        boostDefense(3);
        heal(15);
        iceControlActive = true;
        System.out.println("All attacks now deal +25 bonus damage!");
        System.out.println(" ICE CONTROL ACTIVATED ");
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Steady Guard (Defense +4 | Damage 35-45 | Heal 10)"; }
    @Override 
    public String getSkill2Name() { 
        return "Calm Strike (Defense +1 | Damage 80-90)"; }
    @Override 
    public String getSkill3Name() { 
        return "Ice Control (Defense +3 | Heal 15 | All Attacks +25)"; }
    @Override 
    public int getSkill1Mana() { 
        return 26; }
    @Override 
    public int getSkill2Mana() { 
        return 35; }
    @Override 
    public int getSkill3Mana() { 
        return 55; }

    @Override
    public String getBackstory() {
        return "Dwight Ramos, 'The Ice General,' is a 6'4\" guard/forward with Japanese-American heritage who plays for Gilas Pilipinas. Known for his calm demeanor and steady play, Dwight never gets rattled under pressure.";
    }
}