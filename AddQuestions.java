import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;

static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {
    ArrayList<String> questionToAdd = new ArrayList<String>();
    questionToAdd.add(questioning("Which Room is this Question for?\n1 - Combat\n2 - Boss", new String[] { "1", "2" }));
    questionToAdd.add(questioning("What is the question you want?", 0));

    System.out.println("How many answers do you want?");
    int amount = sc.nextInt();
    sc.nextLine();

    questionToAdd.add("XPOSSIBLE_ANSWERSX");

    String allAnswers = "";
    for (int i = 0; i < amount; i++) {
        allAnswers += questioning("Enter answer number " + i + ".\n", 0) + "|";
    }
    questionToAdd.add(allAnswers);

    questionToAdd.add("XCORRECT_ANSWERSX");

    System.out.println("Which answer was correct? (Numerical)");
    questionToAdd.add(sc.nextLine());

    String toWrite = "";

    questionToAdd.set(0, "" + questionToAdd.get(0) + "-" + (int) Math.floor(Math.random() * Integer.MAX_VALUE));

    questionToAdd.add(questioning("Add a possible hint for the question if a studynote is used.", 0));

    for (String i : questionToAdd) {
        toWrite += i + "~";
    }

    writeQuestionToFile(toWrite);

}

public static String questioning(String q, String[] a) {
    String answer = printQuestion(q);
    while (!checkAnswer(answer, a)) {
        System.out.println("That is not an applicable answer. Try again.\n");
        answer = printQuestion(q);
    }

    String makeSure = questioning("Are you sure that |" + answer + "| is what you want?\n0 - Yes\n1 - No",
            new String[] { "0", "1" }, false);

    if (makeSure.equals("1")) {
        return questioning(q, a);
    }

    return answer;

}

public static String questioning(String q, int DOESNTMATTER) {
    String answer = printQuestion(q);

    String makeSure = questioning("Are you sure that |" + answer + "| is what you want?\n0 - Yes\n1 - No",
            new String[] { "0", "1" }, false);

    if (makeSure.equals("1")) {
        return questioning(q, 1);
    }

    return answer;

}

public static String questioning(String q, String[] a, boolean DOESNTMATTER) {
    String answer = printQuestion(q);
    while (!checkAnswer(answer, a)) {
        System.out.println("That is not an applicable answer. Try again.\n");
        answer = printQuestion(q);
    }

    return answer;
}

public static String printQuestion(String q) {
    System.out.println(q);
    return sc.nextLine();
}

public static boolean checkAnswer(String toCheck, String[] checkWith) {
    for (String i : checkWith) {
        if (i.equals(toCheck)) {
            return true;
        }
    }
    return false;
}

public static void writeQuestionToFile(String toWrite) {
    try (PrintWriter out = new PrintWriter(new FileWriter("questions.txt", true))) {
        out.println(toWrite);

    } catch (IOException e) {
        System.out.println("Error writing to questions.txt: " + e.getMessage());
    }
}