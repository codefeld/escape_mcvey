import java.util.Random;
import java.util.Scanner;

public class PlayerInput {
    static Scanner sc = new Scanner(System.in);
    static Random ran = new Random();

    public static String askInput(String displayQuestion) {
        System.out.println(displayQuestion);
        return sc.nextLine();
    }

    // Temporary Method, make decison later
    public static int makeChoice(int numChoices) {
        boolean keepGoing = true;
        int num = 0;
        while (keepGoing) {
            try {
                num = sc.nextInt();
                if(num > numChoices || num <= 0) {
                    throw new Exception();
                }
                keepGoing = false;
            } catch (Exception e) {
                System.out.println("Oops. That's not an option. Try entering an integer number.");
            } finally {
                sc.nextLine();
            }
        }

        //System.out.println("Num ansmerwed: " + num);
        return num;
        
       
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

    public static int getRandom(int range) {
        return ran.nextInt(0, range);
    }
}
