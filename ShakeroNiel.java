import java.util.Random;

public class ShakeroNiel extends Character {
    private final Random random = new Random();

    public ShakeroNiel() {
        super("ShakeroNiel", "The Gentle Giant", 400, 230, 4);
    }

    @Override
    public void useSkill1(Character target) {
    if (!useMana(30)) return;
    incrementTurnCounter();
    System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Towering Block!");
    boostDefense(2);
    int damage = 100 + random.nextInt(11);  
    target.takeDamage(damage);
    heal(12);
    target.restoreMana(20);
    }

    @Override
    public void useSkill2(Character target) {
        if (!useMana(40)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Paint Dominator!");
        boostDefense(1);
        heal(15);
        int damage = 60 + random.nextInt(11); 
        target.takeDamage(damage);
        target.restoreMana(25);
    }

    @Override
    public void useSkill3(Character target) {
        if (!useMana(55)) return;
        incrementTurnCounter();
        System.out.println("\n[Turn " + turnCounter + "] " + name + " uses Titan Slam!");
        System.out.println(" Cloyd's Crushing Crater!!! ");
        boostDefense(1);
        int damage = 80 + random.nextInt(11); 
        target.takeDamage(damage);
        target.restoreMana(30);
    }

    @Override 
    public String getSkill1Name() { 
        return "Towering Block (Defense +2 | Damage 40-50 | Heal 12)"; }
    @Override 
    public String getSkill2Name() { 
        return "Paint Dominator (Defense +1 | Damage 60-70 | Heal 15)"; }
    @Override 
    public String getSkill3Name() { 
        return "Titan Slam (Defense +1 | Damage 80-90)"; }
    @Override 
    public int getSkill1Mana() { 
        return 30; }
    @Override 
    public int getSkill2Mana() { 
        return 40; }
    @Override 
    public int getSkill3Mana() { 
        return 55; }

    @Override
    public String getBackstory() {
        return "June Mar Fajardo, known as 'The Gentle Giant,' is a 6'10\" center who dominates the paint with his incredible size and soft touch. A 10-time PBA MVP, he's the most decorated player in Philippine basketball history.";
    }
}