import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
       
       
        System.out.println("┌─────────────────────────────────────────────────────────────────┐");
        System.out.println("│                                                                 │");
        System.out.println("│    █████╗ ██╗     ██╗     ███████╗████████╗ █████╗ ██████╗ ███████╗");
        System.out.println("│   ██╔══██╗██║     ██║     ██╔════╝╚══██╔══╝██╔══██╗██╔══██╗██╔════╝");
        System.out.println("│   ███████║██║     ██║     ███████╗   ██║   ███████║██████╔╝███████╗");
        System.out.println("│   ██╔══██║██║     ██║     ╚════██║   ██║   ██╔══██║██╔══██╗╚════██║");
        System.out.println("│   ██║  ██║███████╗███████╗███████║   ██║   ██║  ██║██║  ██║███████║");
        System.out.println("│   ╚═╝  ╚═╝╚══════╝╚══════╝╚══════╝   ╚═╝   ╚═╝  ╚═╝╚═╝  ╚═╝╚══════╝");
        System.out.println("│                                                                 │");
        System.out.println("│    ██████╗  █████╗ ████████╗████████╗██╗     ███████╗           │");
        System.out.println("│    ██╔══██╗██╔══██╗╚══██╔══╝╚══██╔══╝██║     ██╔════╝           │");
        System.out.println("│    ██████╔╝███████║   ██║      ██║   ██║     █████╗             │");
        System.out.println("│    ██╔══██╗██╔══██║   ██║      ██║   ██║     ██╔══╝             │");
        System.out.println("│    ██████╔╝██║  ██║   ██║      ██║   ███████╗███████╗           │");
        System.out.println("│    ╚═════╝ ╚═╝  ╚═╝   ╚═╝      ╚═╝   ╚══════╝╚══════╝           │");
        System.out.println("│                                                                 │");
        System.out.println("│                     █████╗ ██████╗ ███████╗███╗   ██╗ █████╗    │");
        System.out.println("│                    ██╔══██╗██╔══██╗██╔════╝████╗  ██║██╔══██╗   │");
        System.out.println("│                    ███████║██████╔╝█████╗  ██╔██╗ ██║███████║   │");
        System.out.println("│                    ██╔══██║██╔══██╗██╔══╝  ██║╚██╗██║██╔══██║   │");
        System.out.println("│                    ██║  ██║██║  ██║███████╗██║ ╚████║██║  ██║   │");
        System.out.println("│                    ╚═╝  ╚═╝╚═╝  ╚═╝╚══════╝╚═╝  ╚═══╝╚═╝  ╚═╝   │");
        System.out.println("│                                                                 │");
        System.out.println("│   buffering.....                                                │");
        System.out.println("├─────────────────────────────────────────────────────────────────┤");

        scanner.nextLine();

        
        System.out.println("SELECT GAME MODE:\n");
        System.out.println("1. PVP (Player vs Player)");
        System.out.println("2. PVC (Player vs Computer)");
        System.out.println("3. ARCADE MODE (Battle All 7 Opponents)\n");

        int gameMode = getValidInput(1, 3, "Enter your choice (1-3): ");

        switch (gameMode) {
            case 1 -> playPVP();
            case 2 -> playPVC();
            case 3 -> playArcade();
        }
    }

    private static void playPVP() {
        System.out.println("\n===========================================");
        System.out.println("           PVP MODE - PLAYER VS PLAYER     ");
        System.out.println("===========================================\n");

        List<Character> allCharacters = getAllCharacters();

        
        System.out.println("PLAYER 1 - SELECT YOUR FIGHTER:\n");
        displayCharacterList(allCharacters);
        int p1Choice = getValidInput(1, allCharacters.size(), "Player 1, enter your choice (1-8): ");
        Character player1 = createNewCharacter(p1Choice - 1);
        displayBackstory(player1);

        
        System.out.println("\n\nPLAYER 2 - SELECT YOUR FIGHTER:\n");
        displayCharacterList(allCharacters);
        int p2Choice = getValidInput(1, allCharacters.size(), "Player 2, enter your choice (1-8): ");
        Character player2 = createNewCharacter(p2Choice - 1);
        displayBackstory(player2);

        System.out.println("\n===========================================");
        System.out.println("           LET THE BATTLE BEGIN!           ");
        System.out.println("===========================================\n");

        battleLoop(player1, player2, true);
    }

    private static void playPVC() {
        System.out.println("\n===========================================");
        System.out.println("       PVC MODE - PLAYER VS COMPUTER       ");
        System.out.println("===========================================\n");

        List<Character> allCharacters = getAllCharacters();

        
        System.out.println("SELECT YOUR FIGHTER:\n");
        displayCharacterList(allCharacters);
        int playerChoice = getValidInput(1, allCharacters.size(), "Enter your choice (1-8): ");
        Character player = createNewCharacter(playerChoice - 1);
        displayBackstory(player);

        // Random Computer Opponent
        int opponentIndex;
        do {
            opponentIndex = random.nextInt(allCharacters.size());
        } while (opponentIndex == playerChoice - 1);

        Character opponent = createNewCharacter(opponentIndex);

        System.out.println("\n===========================================");
        System.out.println("YOUR OPPONENT: " + opponent.getName() + " - \"" + opponent.getNickname() + "\"");
        System.out.println("===========================================");
        displayBackstory(opponent);

        System.out.println("\n===========================================");
        System.out.println("           LET THE BATTLE BEGIN!           ");
        System.out.println("===========================================\n");

        battleLoop(player, opponent, false);
    }

    private static void playArcade() {
        System.out.println("\n===========================================");
        System.out.println("     ARCADE MODE - DEFEAT ALL OPPONENTS    ");
        System.out.println("===========================================\n");

        List<Character> allCharacters = getAllCharacters();

        
        System.out.println("SELECT YOUR FIGHTER:\n");
        displayCharacterList(allCharacters);
        int playerChoice = getValidInput(1, allCharacters.size(), "Enter your choice (1-8): ");
        Character player = createNewCharacter(playerChoice - 1);
        displayBackstory(player);

        // Create list of opponents 
        List<Character> opponents = new ArrayList<>();
        for (int i = 0; i < allCharacters.size(); i++) {
            if (i != playerChoice - 1) {
                opponents.add(createNewCharacter(i));
            }
        }

        int wins = 0;
        System.out.println("\n===========================================");
        System.out.println("  YOU MUST DEFEAT " + opponents.size() + " BASKETBALL PLAYERS!!  ");
        System.out.println("===========================================\n");

        for (int i = 0; i < opponents.size(); i++) {
            Character opponent = opponents.get(i);
            
            System.out.println("\n╔═══════════════════════════════════════╗");
            System.out.println("║   ROUND " + (i + 1) + " OF " + opponents.size() + "                          ║");
            System.out.println("╚═══════════════════════════════════════╝");
            System.out.println("\nOPPONENT: " + opponent.getName() + " - \"" + opponent.getNickname() + "\"");
            System.out.println("Wins: " + wins + "\n");
            displayBackstory(opponent);

            System.out.println("\nPress Enter to start the battle...");
            scanner.nextLine();

            battleLoop(player, opponent, false);

            if (!player.isAlive()) {
                System.out.println("\n===========================================");
                System.out.println("        GAME OVER - YOU WERE DEFEATED      ");
                System.out.println("     Total Wins: " + wins + " out of " + opponents.size());
                System.out.println("===========================================");
                return;
            }

            wins++;
            System.out.println("\n ROUND " + (i + 1) + " COMPLETE! ");
            System.out.println("Wins: " + wins + " / " + opponents.size());

            if (i < opponents.size() - 1) {
                
                // Reset player stats to next fight
                player.resetStats();
                System.out.println("\n" + player.getName() + " has been fully restored!");
                System.out.println("HP: " + player.getHp() + "/" + player.getMaxHp());
                System.out.println("Mana: " + player.getMana() + "/" + player.getMaxMana());
                System.out.println("Defense: " + player.getDefense());
                System.out.println("\nPress Enter to continue to the next round...");
                scanner.nextLine();
            }
        }

        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║   ARCADE MODE COMPLETE!           ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("\n" + player.getName() + " has defeated all opponents!");
        System.out.println("Perfect Score: " + wins + " / " + opponents.size());
        System.out.println("\nYOU ARE THE ULTIMATE CHAMPION!");
    }

    private static void battleLoop(Character player, Character opponent, boolean isPVP) {
    Random random = new Random();
    boolean playerTurn = random.nextBoolean(); // Randomly decide who will start
    
        System.out.println("\n===========================================");
        if (playerTurn) {
        if (isPVP) {
            System.out.println("   PLAYER 1 WINS THE TIP-OFF AND STARTS!   ");
        } else {
            System.out.println("       YOU WIN THE TIP-OFF AND START!      ");
        }
        } else {
        if (isPVP) {
            System.out.println("   PLAYER 2 WINS THE TIP-OFF AND STARTS!   ");
        } else {
            System.out.println("    OPPONENT WINS THE TIP-OFF AND STARTS!  ");
        }
        }
        System.out.println("===========================================\n");
    
        
        try {
        Thread.sleep(1500);
        } catch (InterruptedException e) {
        
        }
    
        while (player.isAlive() && opponent.isAlive()) {
        if (playerTurn) {
            if (isPVP) {
                System.out.println("\n>>> PLAYER 1'S TURN <<<");
            }
            playerTurn(player, opponent);
        } else {
            if (isPVP) {
                System.out.println("\n>>> PLAYER 2'S TURN <<<");
                playerTurn(opponent, player);
            } else {
                opponentTurn(player, opponent);
            }
        }
        playerTurn = !playerTurn;

        if (!player.isAlive() || !opponent.isAlive()) {
            break;
        }

        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
        }

        
        System.out.println("\n===========================================");
        if (player.isAlive()) {
        System.out.println(" VICTORY! " + player.getName() + " WINS! ");
        } else {
        System.out.println(" DEFEAT! " + opponent.getName() + " WINS! ");
        }
        System.out.println("===========================================");
}

    private static void playerTurn(Character player, Character opponent) {
        System.out.println("\n==========================================================");
        System.out.println("                " + player.getName() + "'s TURN              ");
        System.out.println("==========================================================");
        displayStats(player, opponent);

        System.out.println("\nCHOOSE YOUR ACTION:");
        System.out.println("1. " + player.getSkill1Name() + " (Mana: " + player.getSkill1Mana() + ")");
        System.out.println("2. " + player.getSkill2Name() + " (Mana: " + player.getSkill2Mana() + ")");
        System.out.println("3. " + player.getSkill3Name() + " (Mana: " + player.getSkill3Mana() + ")");

        int choice = getValidInput(1, 3, "Enter your choice (1-3): ");

        System.out.println();
        switch (choice) {
            case 1 -> player.useSkill1(opponent);
            case 2 -> player.useSkill2(opponent);
            case 3 -> player.useSkill3(opponent);
        }
    }

    private static void opponentTurn(Character player, Character opponent) {
        System.out.println("\n===========================================");
        System.out.println("           OPPONENT'S TURN                    ");
        System.out.println("=============================================");

        
        int skill = random.nextInt(3) + 1;
        int attempts = 0;

        while (attempts < 3) {
            boolean canUse = false;
            switch (skill) {
                case 1 -> canUse = opponent.getMana() >= opponent.getSkill1Mana();
                case 2 -> canUse = opponent.getMana() >= opponent.getSkill2Mana();
                case 3 -> canUse = opponent.getMana() >= opponent.getSkill3Mana();
            }

            if (canUse) {
                break;
            }

            skill = (skill % 3) + 1;
            attempts++;
        }

        switch (skill) {
            case 1 -> opponent.useSkill1(player);
            case 2 -> opponent.useSkill2(player);
            case 3 -> opponent.useSkill3(player);
        }
    }

    private static void displayStats(Character player, Character opponent) {
        System.out.println("\n[PLAYER] " + player.getName() + " (Turns: " + player.getTurnCounter() + ")");
        System.out.println("HP: " + player.getHp() + "/" + player.getMaxHp() + " | Mana: " + player.getMana() + "/"
                + player.getMaxMana() + " | Defense: " + player.getDefense());

        System.out.println("\n[OPPONENT] " + opponent.getName() + " (Turns: " + opponent.getTurnCounter() + ")");
        System.out.println("HP: " + opponent.getHp() + "/" + opponent.getMaxHp() + " | Mana: " + opponent.getMana()
                + "/" + opponent.getMaxMana() + " | Defense: " + opponent.getDefense());
    }

    private static void displayCharacterList(List<Character> characters) {
        for (int i = 0; i < characters.size(); i++) {
            Character c = characters.get(i);
            System.out.println((i + 1) + ". " + c.getName() + " - \"" + c.getNickname() + "\"");
            System.out.println(
                    "   HP: " + c.getMaxHp() + " | Mana: " + c.getMaxMana() + " | Defense: " + c.getBaseDefense());
            System.out.println();
        }
    }

    private static void displayBackstory(Character character) {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║           CHARACTER STORY             ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println(character.getBackstory());
    }

    private static List<Character> getAllCharacters() {
        List<Character> allCharacters = new ArrayList<>();
        allCharacters.add(new LarryBird());
        allCharacters.add(new ChefCurry());
        allCharacters.add(new Wembymama());
        allCharacters.add(new ShakeroNiel());
        allCharacters.add(new Lebrony());
        allCharacters.add(new Kowbe());
        allCharacters.add(new Airjordan());
        allCharacters.add(new Luca());
        return allCharacters;
    }

    private static int getValidInput(int min, int max, String prompt) {
        int choice = -1;
        while (choice < min || choice > max) {
            System.out.print(prompt);
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice < min || choice > max) {
                    System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return choice;
    }

    private static Character createNewCharacter(int index) {
        return switch (index) {
            case 0 -> new LarryBird();
            case 1 -> new ChefCurry();
            case 2 -> new Wembymama();
            case 3 -> new ShakeroNiel();
            case 4 -> new Lebrony();
            case 5 -> new Kowbe();
            case 6 -> new Airjordan();
            case 7 -> new Luca();
            default -> new LarryBird();
        };
    }
}