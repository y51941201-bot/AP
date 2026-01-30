import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        World world = new World();

        // --- 0. GAME HEADER (ASCII ART) ---
        System.out.println("==========================================");
        System.out.println("⚡   WIZARD BATTLE: HOGWARTS LEGACY     ⚡");
        System.out.println("==========================================");

        // --- 1. SETUP OBJECTS ---
        Weapon harryWand = new Weapon("Holly Wand", 12, "Phoenix feather core");
        Weapon voldemortWand = new Weapon("Elder Wand", 16, "Deathly Hallow");
        Item potion = new Item("Wiggenweld Potion", "Heals HP", 50);

        System.out.println("\n🎩 The Sorting Hat is placed on your head...");

        String[] houses = {"Gryffindor", "Slytherin", "Ravenclaw", "Hufflepuff"};
        String myHouse = houses[rand.nextInt(houses.length)];

        System.out.println("The Hat shouts: \"" + myHouse.toUpperCase() + "!\"");
        System.out.println("------------------------------------------");

        Player harry;

        switch (myHouse) {
            case "Gryffindor":
                System.out.println("🦁 Bonus: High Health (Bravery)");
                harry = new Player("Harry (Gryffindor)", 130, 40, 10, true);
                break;
            case "Slytherin":
                System.out.println("🐍 Bonus: High Damage (Ambition)");
                harry = new Player("Harry (Slytherin)", 100, 40, 15, true);
                break;
            case "Ravenclaw":
                System.out.println("🦅 Bonus: High Mana (Wisdom)");
                harry = new Player("Harry (Ravenclaw)", 100, 80, 10, true);
                break;
            default: // Hufflepuff
                System.out.println("🦡 Bonus: Balanced Stats (Loyalty)");
                harry = new Player("Harry (Hufflepuff)", 115, 50, 12, true);
                break;
        }

        harry.equipWeapon(harryWand);
        harry.giveItem(potion);

        Player voldemort = new Player("Lord Voldemort", 150, 100, 14, false);
        voldemort.equipWeapon(voldemortWand);

        world.setPlayer(harry);
        world.setEnemy(voldemort);

        System.out.println("\nThe Duel begins now!");

        // --- 3. BATTLE LOOP ---
        while (!world.isGameOver()) {

            printStatus(harry, voldemort);

            System.out.println("\nChoose your spell:");
            System.out.println("1. ⚡ Expelliarmus (Damage + Restore small MP)");
            System.out.println("2. 🔥 Sectumsempra (Huge Damage, Costs 20 MP)");
            System.out.println("3. ✨ Meditate (Restore 25 MP)");
            System.out.println("4. 🧪 Drink Potion");
            System.out.print("> ");

            int choice = -1;
            if (scanner.hasNextInt()) choice = scanner.nextInt();
            else scanner.next();

            System.out.println("------------------------------------------");

            // --- PLAYER TURN ---
            if (choice == 1) {
                harry.castExpelliarmus(voldemort);
            } else if (choice == 2) {
                harry.castDarkMagic(voldemort);
            } else if (choice == 3) {
                harry.meditate();
            } else if (choice == 4) {
                if (harry.getItem() != null) harry.drinkPotion();
                else System.out.println("Empty pockets! No potions left.");
            } else {
                System.out.println("Harry panicked and did nothing!");
            }

            if (!voldemort.isAlive()) break;

            // --- ENEMY TURN (AI) ---
            System.out.println("\n--- The Dark Lord's Turn ---");
            try { Thread.sleep(800); } catch (Exception e) {}

            if (voldemort.getCurrentMp() >= 20 && rand.nextInt(100) < 40) {
                voldemort.castDarkMagic(harry);
            } else {
                voldemort.castExpelliarmus(harry);
            }

            System.out.println("------------------------------------------\n");
        }

        // --- ENDING ---
        System.out.println("******************************************");
        if (world.getWinner() == harry) {
            System.out.println("🏆 VICTORY! Hogwarts is safe once again.");
        } else {
            System.out.println("💀 GAME OVER. The world is lost.");
        }
        System.out.println("******************************************");
        scanner.close();
    }


    public static void printStatus(Player p1, Player p2) {
        System.out.println(String.format("%-20s HP: %-10s MP: %-10s",
                p1.getName(), p1.getCurrentHp(), p1.getCurrentMp()));
        System.out.println(String.format("%-20s HP: %-10s MP: %-10s",
                p2.getName(), p2.getCurrentHp(), p2.getCurrentMp()));
    }
}