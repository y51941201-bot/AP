import java.util.Random;

public class Player {
    private String name;
    private int currentHp;
    private int maxHp;
    private int currentMp; //
    private int maxMp;     //
    private int magicPower;
    private boolean isHero;
    private Weapon wand;
    private Item potion;

    private Random rand = new Random();

    // 构造函数更新：增加了 maxMp
    public Player(String name, int maxHp, int maxMp, int magicPower, boolean isHero) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.maxMp = maxMp;
        this.currentMp = maxMp; //
        this.magicPower = magicPower;
        this.isHero = isHero;
    }


    public void castExpelliarmus(Player target) {
        System.out.println(this.name + " shouts: \"EXPELLIARMUS!\" ⚡");

        this.recoverMp(5);

        if (rand.nextInt(100) < 15) {
            System.out.println("💨 MISS! " + target.getName() + " apparated away!");
            return;
        }


        int wandPower = (this.wand != null) ? this.wand.getDamage() : 0;
        int damage = this.magicPower + wandPower;
        int variance = (int)(damage * 0.2);
        damage = damage - variance + rand.nextInt(variance * 2 + 1);

        target.takeDamage(damage);
        System.out.println("💥 The red light hits " + target.getName() + " for " + damage + " damage!");
    }

    public void castDarkMagic(Player target) {
        int manaCost = 20; //


        if (this.currentMp < manaCost) {
            System.out.println("💧 NOT ENOUGH MANA! The spell fizzles out...");
            return;
        }

        this.currentMp -= manaCost;
        String spellName = isHero ? "SECTUMSEMPRA" : "AVADA KEDAVRA";
        System.out.println(this.name + " (" + currentMp + " MP) screams: \"" + spellName + "!\"");

        int wandPower = (this.wand != null) ? this.wand.getDamage() : 0;
        int damage = (this.magicPower + wandPower) * 2;

        target.takeDamage(damage);
        System.out.println("⚔️ A dark slash cuts " + target.getName() + " for " + damage + " MASSIVE damage!");
    }

    public void meditate() {
        System.out.println("✨ " + this.name + " is focusing magic energy...");
        recoverMp(25);
    }

    public void takeDamage(int dmg) {
        this.currentHp -= dmg;
        if (this.currentHp < 0) this.currentHp = 0;
    }

    public void recoverMp(int amount) {
        this.currentMp += amount;
        if (this.currentMp > maxMp) this.currentMp = maxMp;
        System.out.println("🔹 Mana restored! (+"+amount+")");
    }

    public void drinkPotion() {
        if (this.potion != null) {
            int heal = potion.getHealAmount();
            this.currentHp += heal;
            if (this.currentHp > maxHp) this.currentHp = maxHp;
            System.out.println("🧪 " + this.name + " drinks " + potion.getName() + " (+"+heal+" HP).");
            this.potion = null;
        }
    }

    // Getters & Setters
    public void equipWeapon(Weapon w) { this.wand = w; }
    public void giveItem(Item i) { this.potion = i; }
    public Item getItem() { return potion; }
    public boolean isAlive() { return currentHp > 0; }
    public String getName() { return name; }
    public int getCurrentHp() { return currentHp; }
    public int getMaxHp() { return maxHp; }
    public int getCurrentMp() { return currentMp; }
    public int getMaxMp() { return maxMp; }
}