import java.util.Scanner;

public class PlayerInput {
    static Scanner sc = new Scanner(System.in);

    public static String askInput(String displayQuestion){
        System.out.println(displayQuestion);
        return sc.nextLine();
    }

    // Temporary Method, make decison later
    public static int makeChoice(int choice) {
        boolean keepGoing = true;
        int num = 0;
        while (keepGoing) {
            try {
                num = sc.nextInt();
                keepGoing = false;
            } catch (Exception e) {
                System.out.println("Oops. That's not an option. Try entering an integer number.");
            } finally {
                sc.nextLine();
            }
        }

        return num;
        
       
    }

    public static void clear() {
        sc.nextLine();
    }
}
