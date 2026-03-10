public abstract class Character {
    protected String name;
    protected String nickname;
    protected int maxHp;
    protected int hp;
    protected int maxMana;
    protected int mana;
    protected int baseDefense;
    protected int defense;
    protected int turnCounter;

    public Character(String name, String nickname, int maxHp, int maxMana, int baseDefense) {
        this.name = name;
        this.nickname = nickname;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.baseDefense = baseDefense;
        this.defense = baseDefense;
        this.turnCounter = 0;
    }

    public void takeDamage(int damage) {
        int actualDamage = Math.max(0, damage - defense);
        hp -= actualDamage;
        if (hp < 0)
            hp = 0;
        System.out.println(name + " takes " + actualDamage + " damage! (HP: " + hp + "/" + maxHp + ")");
    }

    public void heal(int amount) {
        hp += amount;
        if (hp > maxHp)
            hp = maxHp;
        System.out.println(name + " heals " + amount + " HP! (HP: " + hp + "/" + maxHp + ")");
    }

    public void boostDefense(int amount) {
        // Reset defense to base if we're past turn 12
        if (turnCounter >= 12) {
            resetDefense();
            System.out.println("Defense reset to base due to extended battle!");
        }
        defense += amount;
        System.out.println(name + "'s defense increases by " + amount + "! (Defense: " + defense + ")");
    }

    public void resetDefense() {
        defense = baseDefense;
        System.out.println(name + "'s defense resets to base! (Defense: " + defense + ")");
    }

    public boolean useMana(int amount) {
        if (mana >= amount) {
            mana -= amount;
            return true;
        }
        System.out.println(name + " doesn't have enough mana! (Need: " + amount + ", Have: " + mana + ")");
        return false;
    }

    public void restoreMana(int amount) {
        mana += amount;
        if (mana > maxMana)
            mana = maxMana;
        System.out.println(name + " regenerates " + amount + " mana! (Mana: " + mana + "/" + maxMana + ")");
    }

    public void incrementTurnCounter() {
        turnCounter++;
        // Auto-reset defense every 12 turns
        if (turnCounter % 12 == 0 && turnCounter > 0) {
            
            resetDefense();
            System.out.println("Battle intensity increases! All defense bonuses reset!");
        }
    }

    public void resetStats() {
        this.hp = maxHp;
        this.mana = 0;
        this.defense = baseDefense;
        this.turnCounter = 0;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getNickname() {
        return nickname;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getMana() {
        return mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public int getDefense() {
        return defense;
    }

    public int getBaseDefense() {
        return baseDefense;
    }

    public int getTurnCounter() {
        return turnCounter;
    }

    // Abstract methods
    public abstract void useSkill1(Character target);
    public abstract void useSkill2(Character target);
    public abstract void useSkill3(Character target);
    public abstract String getSkill1Name();
    public abstract String getSkill2Name();
    public abstract String getSkill3Name();
    public abstract int getSkill1Mana();
    public abstract int getSkill2Mana();
    public abstract int getSkill3Mana();
    public abstract String getBackstory();
}
