import java.util.*;

public class GameRun {
    public static void main(String args[]) {
        intro();
        Player p = chooseDifficulty();
        Base.reset();
        String[] flavorText = createTextArray();
        int textNum = 0;
        while (lose(p) == false) {
            ArrayList<Room> floor1 = Base.addFloor();
            BossRoom b1 = new BossRoom();
            b1.setBossName("Mr. Trickster");
            floor1.add(b1);
            for(Room r: floor1){
                r.runRoom(p);
                p.displayStats();
                // Display flavor text after room
                if(textNum > -1 && textNum < flavorText.length) {
                    System.out.println(flavorText[textNum]);
                    textNum++;
                }
                // Check if lost game
                if (lose(p)) {
                    break;
                } else {
                    display(p);
                }
            }
            // Break out of game loop if lost
            if (lose(p)) {
                break;
            }
            beatFloor(1);
            ArrayList<Room> floor2 = Base.addFloor();
            BossRoom b2 = new BossRoom();
            b2.setBossName("Dr. Datastructure");
            floor2.add(b2);
            for(Room r: floor2){
                r.runRoom(p);
                p.displayStats();
                // Display flavor text after room
                if(textNum > -1 && textNum < flavorText.length) {
                    System.out.println(flavorText[textNum]);
                    textNum++;
                }
                // Check if lost game
                if (lose(p)) {
                    break;
                } else {
                    display(p);
                }
            }
            if (lose(p)) {
                break;
            }
            beatFloor(2);
            ArrayList<Room> floor3 = Base.addFloor();
            BossRoom b3 = new BossRoom();
            b3.setBossName("Kaylynn Borror, Destroyer of Borrdom");
            floor3.add(b3);
            for(Room r: floor3){
                r.runRoom(p);
                p.displayStats();
                // Display flavor text after room
                if(textNum > -1 && textNum < flavorText.length) {
                    System.out.println(flavorText[textNum]);
                    textNum++;
                }
                // Check if lost game
                if (lose(p)) {
                    break;
                } else {
                    display(p);
                }
            }
            if (lose(p)) {
                break;
            }
            outro();
            p.setGpa(0);
           
        }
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
        choice = PlayerInput.makeChoice(2);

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

    public static boolean lose(Player p) {
        if (p.getGpa() <= 1.5) {
            System.out.println("I have bad news. You have neglected your GPA and it has reached " + String.valueOf(p.getGpa()) + ". As a result of having such low GPA, you have been expelled from Miami University.");
            return true;
        } else if (p.getHappiness() <= 0) {
            System.out.println("I have bad news. You have neglected your happiness and it has reached a level of " + String.valueOf(p.getHappiness()) + ". As a result, you are too depressed to carry on with your studies and spend the rest of your days moping in misery.");
            return true;
        }
        return false;
    }

    public static void display(Player p) {
        System.out.println("Your current stats are as follows:");
        System.out.println("GPA: " + String.valueOf(p.getGpa()));
        System.out.println("Happiness: " + String.valueOf(p.getHappiness()));
        System.out.println("Credit Hours: " + String.valueOf(p.getCreditHours()));
    }

    // Flavor text for the successful end of the game
    public static void outro() {

        System.out.println(
                "Miami red ballloons flood the halls as excited students spill out from each and every floor.");
        System.out.println("It's May and your last exam is over.");
        System.out.println("You have earned three credit hours, the amount needed to graduate!");
        System.out.println("You did it! You graduated and escaped from McVey!");

    }

    public static String[] createTextArray() {
        String[] arr = new String[6];
        arr[0] = "\nHmm. That was a tricky one\n";
        arr[1] = "\nTechnology. T E C H N O L O G Y. So... much... technology.\n";
        arr[2] = "\nMcVey, more like McBoring. Am I right?\n";
        arr[3] = "\nThis actually ain't so bad after all.\n";
        arr[4] = "\nThis Data Science Building has a really great structure. A data structure if you will!\n";
        arr[5] = "\nWow. Kaylynn Borror is such an awesome professor!\n";

        return arr;
    }

    public static void beatFloor(int floorNum) {
        System.out.println("*************************************");
        if (floorNum == 1) {
            System.out.println("You've made it through the first floor! It definitely won't get harder from here...");
            System.out.println("Welcome to the second floor, where you get to do it all over again but it's trickier!");
        }
        else if (floorNum == 2) {
            System.out.println("You conquered the second floor! Let's see if you can keep it up for one last floor...");
            System.out.println("Welcome to the third floor, you've almost graduated from Miami!");
        }
        System.out.println("*************************************");
    }
}
