import java.util.Scanner;

public class PlayerInput {
    static Scanner sc = new Scanner(System.in);

    public static String askInput(String displayQuestion) {
        System.out.println(displayQuestion);
        return sc.nextLine();
    }

    // Temporary Method, make decison later
    public static int makeChoice(int choice) {
        return sc.nextInt();
    }

    public static void clear() {
        sc.nextLine();
    }

    //checkanswer("This is an answer!", new String[]{"This is an answer!", "this is also an answer"});
    public static boolean checkAnswer(String toCheck, String[] checkWith) {
        for (String i : checkWith) {
            if (i.equals(toCheck)) {
                return true;
            }
        }
        return false;
    }
}
