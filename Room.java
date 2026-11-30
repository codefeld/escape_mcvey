import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public abstract class Room {
    // Instance Properties
    // 0: Puzzle, 1: Combat, 2: Boss, 3: Reward
    private int roomType;
    private final int creditHours;
    private String name;
    private PlayerInput input;

    // Constructors

    /**
     * - Constrctor that specifies all isntance properties to be set
     * -
     * - @param type The type of room this will be (0: Puzzle, 1: Combat, 2: Boss,
     * 3:
     * - Reward)
     * - @param cr The number of credithours
     * - @param n The name of the room
     */

    // 0 - Combat
    // 1 - Boss
    protected ArrayList<Question> readFile(int roomType) {
        ArrayList<String> fileContent = new ArrayList<>();
        ArrayList<Question> ret = new ArrayList<Question>();
        try {
            for (String line : Files.readAllLines(Path.of("questions.txt"))) {
                if (!line.trim().startsWith("//") && !line.isBlank()) {
                    fileContent.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return ret;
        }

        for (String line : fileContent) {
            String remaining = line;

            // 1. Room type and ID
            String id = remaining.substring(0, remaining.indexOf("~"));
            String questionRoomType = id.substring(0, id.indexOf("-"));
            remaining = remaining.substring(remaining.indexOf("~") + 1);

            // 2. Question text
            String questionText = remaining.substring(0, remaining.indexOf("~"));
            remaining = remaining.substring(remaining.indexOf("~") + 1);

            // 3. Skip "XPOSSIBLE_ANSWERSX"
            remaining = remaining.substring(remaining.indexOf("~") + 1);

            // 4. Options (mini loop per "|")
            String answersBlock = remaining.substring(0, remaining.indexOf("~"));
            remaining = remaining.substring(remaining.indexOf("~") + 1);

            ArrayList<String> options = new ArrayList<>();
            while (answersBlock.contains("|")) {
                options.add(answersBlock.substring(0, answersBlock.indexOf("|")));
                answersBlock = answersBlock.substring(answersBlock.indexOf("|") + 1);
            }

            // 5. Skip "XCORRECT_ANSWERSX"
            remaining = remaining.substring(remaining.indexOf("~") + 1);

            // 6. Correct answer
            String correctAnswer = remaining.substring(0, remaining.indexOf("~"));
            remaining = remaining.substring(remaining.indexOf("~") + 1);

            // 7. Hint
            String hint = remaining.substring(0, remaining.indexOf("~"));
            if (questionRoomType.equals("" + roomType)) {
                Question temp = new Question(questionText, id, correctAnswer, hint);
                for (String i : options) {
                    temp.addAnswerOption(i);
                }
                temp.setCorrectAnswer(Integer.parseInt(correctAnswer) + 1);
                ret.add(temp);
            }
        }

        return ret;
    }

    public Room(int type, int cr, String n) {
        setRoomType(type);
        // Set intial
        if (cr >= 0) {
            this.creditHours = cr;
        } else {
            this.creditHours = 0;
        }
        setName(n);
    }

    /**
     * - Partial constrctor that intializes type to specified value
     * -
     * - @param type The type of room this will be (0: Puzzle, 1: Combat, 2: Boss,
     * 3:
     * - Reward)
     */
    public Room(int type) {
        this(type, 0, "room");
    }

    /**
     * - Empty constructor that intializes all properties to default values
     */
    public Room() {
        this(1, 0, "room");
    }

    // Abstract Methods

    /**
     * - Print out a message about the room
     * -
     * - @param message The message to be printed
     */
    public abstract void displayMessage(Object messageObj);

    /**
     * - Runs the functioanlity of the room
     * - @param player The player accessing the room
     */
    public abstract void runRoom(Player player);

    // Getters and setters

    /**
     * - Get the type of room
     * -
     * - @return The roomType
     */
    public int getRoomType() {
        return this.roomType;
    }

    /**
     * - Set the type of room
     * -
     * - @param type The type to set (0: Puzzle, 1: Combat, 2: Boss, 3: Reward)
     */
    private void setRoomType(int type) {
        if (type > +0 && type <= 3) {
            this.roomType = type;
        }
    }

    /**
     * - Get the number of credit hours rewarded by this room
     * -
     * - @return the number of credit hours rewarded by this room
     */
    public int getCreditHours() {
        return this.creditHours;
    }

    /**
     * - Get the room's name
     * -
     * - @return the room's name
     */
    public String getName() {
        return this.name;
    }

    /**
     * - Set the rooms's name
     * -
     * - @param n the new name
     */
    private void setName(String n) {
        this.name = n;
    }

    public void setInput(PlayerInput inp) {
        this.input = inp;
    }

    public PlayerInput getInput() {
        return this.input;
    }

}