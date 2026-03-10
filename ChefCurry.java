import java.util.Random;

public class ChefCurry extends Character {
    private final Random random = new Random();

    public ChefCurry() {
        super("Chef Curry", "The Underdog", 380, 240, 3);
    }

    @Override
    public void useSkill1(Character target) {
        if (!useMana(25)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Fearless Drive!");
        boostDefense(1);
        int damage = 60 + random.nextInt(11); 
        target.takeDamage(damage);
        heal(12);
        target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(32)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Sharp Shooter!");
        System.out.println(" Vince's Viper Volley ");
        boostDefense(1);
        int damage = 80 + random.nextInt(11); 
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(45)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Grit and Grind!");
        boostDefense(4);
        heal(18);
        int damage = 45 + random.nextInt(11); 
        target.takeDamage(damage);
        System.out.println(" GRIT ACTIVATED ");
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Fearless Drive (Defense +1 | Damage 60-70 | Heal 12)"; }
    @Override 
    public String getSkill2Name() { 
        return "Sharp Shooter (Defense +1 | Damage 80-90)"; }
    @Override 
    public String getSkill3Name() { 
        return "Grit and Grind (Defense +4 | Damage 45-55 | Heal 18)"; }
    @Override 
    public int getSkill1Mana() { 
        return 25; }
    @Override 
    public int getSkill2Mana() { 
        return 32; }
    @Override 
    public int getSkill3Mana() { 
        return 45; }

    @Override
    public String getBackstory() {
        return "Genmar Bragais, 'The Underdog,' is a 5'11\" guard who proves that heart matters more than height. Growing up doubted because of his size, Genmar developed an unbreakable will and fearless mentality.";
    }
}