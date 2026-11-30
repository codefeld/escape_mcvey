import java.util.*;

public class GameRun {
    public static void main(String args[]) {
        intro();
        Player p = chooseDifficulty();
        Base.reset();
        for (int i = 0; i < 3; i++) {

            String[] flavorText = createTextArray();
            int textNum = 0;
            ArrayList<Room> currentFloor = Base.addFloor();
            for (Room r : currentFloor) {
                r.runRoom(p);
                // Display flavor text after room
                if (textNum > -1 && textNum < flavorText.length) {
                    System.out.println(flavorText[textNum]);
                    textNum++;
                }
            }
        }

        outro();
    }

    // ---- Flavor Text methods ----

    // Flavor text for the beginning of the game
    public static void intro() {
        System.out.println("It's a bright and sunny day in August. It's your first day at Miami University!");
        System.out.println("On the horizon, you see a peculiar red brick building with large windows.");
        System.out.println("\nIt's the McVey Data Science Center!\n");
        System.out
                .println("You've got one goal. You need to escape this dreaded building so you can graduate on time.");
    }

    // Set the player difficulty while creating the Player Object
    public static Player chooseDifficulty() {
        // Prompt player for input
        System.out.println("Welcome to Escape From McVey! What difficulty would you like to play?");
        System.out.println("\n1. Normal\n2. Hard");
        System.out.println("Type 1 or 2 to choose?");

        int choice = 0;
        // Get player input for difficulty
        while (choice == 0) {
            try {
                choice = PlayerInput.makeChoice(0);
                if (choice < 1 || choice > 2) {
                    throw new Exception();
                }
            } catch (Exception e) {
                choice = 0;
                System.out.println("Oops. You made an invalid input. Type 1 or 2 to make a choice again.");
            } finally {
                PlayerInput.clear();
            }

        }

        // Create player object wuth slected difficulty
        Player p;
        if (choice == 1) {
            p = new Player(false);
            System.out.println("Normal mode selected!");
        } else {
            p = new Player(true);
            System.out.println("Hard mode selected!");
        }

        return p;
    }

    // Flavor text for the successful end of the game
    public static void outro() {

        System.out.println(
                "Miami red ballloons flood the halls as excited students spill out from each and every floor.");
        System.out.println("It's May and your last exam is over.");
        System.out.println("You did it! You graduated and escaped from McVey!");

    }

    public static String[] createTextArray() {
        String[] arr = new String[6];
        arr[0] = "Hmm. That was a tricky one";
        arr[1] = "Technology. T E C H N O L O G Y. So... much... technology.";
        arr[2] = "McVey, more like McBoring. Am I right?";
        arr[3] = "This actually ain't so ba dafter all";
        arr[4] = "This Data Science Building has a really great structure. A data structure if you will!";
        arr[5] = "Wow. Kaylynn Borror is such an awesome professor!";

        return arr;
    }
}
