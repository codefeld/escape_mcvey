import java.util.ArrayList;
import java.util.Random;

public class CombatRoom extends Room{
    private Exam exam;

    public CombatRoom(int type, int cr, String n, Exam ex) {
        super(type, cr, n);
        setExam(ex);
    }

    public CombatRoom(String def) {
        System.out.println(def);
        Question q = new Question("How old am I?", "1", 3, "Think college kids.");
        q.addAnswerOption("12");
        q.addAnswerOption("54");
        q.addAnswerOption("20");
        Question q2 = new Question("What year is it?", "2", 2, "High as the sky");
        q2.addAnswerOption("1776");
        q2.addAnswerOption("2026");
        q2.addAnswerOption("1812");
        Question q3 = new Question("Who is the professor?", "3", 1, "Check spelling");
        q3.addAnswerOption("Kaylynn Borror");
        q3.addAnswerOption("Kaylynn Boring");
        q3.addAnswerOption("Katelynn Border");
        Exam e = new Exam("file");
        e.addQuestion(q);
        e.addQuestion(q2);
        e.addQuestion(q3);
        this(1, 0, "Mysterious Room", e);
    }

    // 1 - Combat
    // 2 - Boss
    public CombatRoom() {
        // super(1, 6, "Combat Room");
        // setExam(new Exam());
        // ArrayList<Question> quests =  readFile(2);
        // System.out.println("Quest list size: " + quests.size());
        // Random r = new Random();
        // for (int i = 0; i < 4; i++) {
        //     this.getExam().addQuestion(quests.get(r.nextInt(quests.size())));
        //     //this.getExam().addQuestion(quests.get(0));
        // }
        this(1);
    }

    public CombatRoom(int type) {
        super(1, 40, "Combat Room");
        setExam(new Exam());
        ArrayList<Question> quests =  readFile(type);
        //System.out.println("Quest list size: " + quests.size());
        Random r = new Random();
        for (int i = 0; i < 4; i++) {
            //this.getExam().addQuestion(quests.get(r.nextInt(quests.size())));
            this.getExam().addQuestion(quests.get(PlayerInput.getRandom(quests.size())));
            //this.getExam().addQuestion(quests.get(0));
        }
    }

    // Methods

    /**    
     * Displays a question Object
     * @Object the Question to be displayed
     */
    @Override
    public void displayMessage(Object messageObj) {
        // Display the question
        if(messageObj instanceof Question) {
            Question quest = (Question) messageObj;
            System.out.println(quest.toString());
        }
    } 

    /**    
     * Runs the combat room, having players take an exam
     * @param player The Player entering the room
     */
    @Override
    public void runRoom(Player player) {

        System.out.println("|-----------------------------------|");
        // Question # that player is on
        int questionNum = 0;

        // Intro messages
        System.out.println("You entered " + this.getName() + "!");
        System.out.println("An exam awaits you.\n");
        
        // Loop until every questions has been answered
        while(questionNum < exam.getNumQuestions()) {
            // Display the question
            System.out.println("It's time for question " + (questionNum + 1) + ".");
            displayMessage(exam.getQuestion(questionNum));
            
            askForHint(questionNum, player);

            // Answer the question
            System.out.println("Enter your question answer as either \'1\', \'2\',\'3\', etc.: ");
            // Double check if use PlayerINput.makeChoice() or object like I did here
            boolean correct = exam.getQuestion(questionNum).answerQuestion(PlayerInput.makeChoice(exam.getQuestion(questionNum).getNumOptions()));
            System.out.println("Correct answer" + exam.getQuestion(questionNum).getCorrectAnswer());

            if(correct) {
                System.out.println("That's correct, smarty pants!\n");
                player.setGpa(player.getGpa() + 0.2f);  
            } else {
                System.out.println("That's wrong, dumb, dumb!\n");
                player.setGpa(player.getGpa() - 0.2f);
            }

            // Move to next question
            questionNum++;
        }

        //player.

        System.out.println("You completed the exam! Time to leave.");
    }

    public void askForHint(int questionNum, Player p) {
        if(p.getStudyNotes(false) > 0) {

            System.out.println("Would you like to use a study note?");
            System.out.println("Type 1 for yes and 2 for no.");
            int note = PlayerInput.makeChoice(2);
            if(note == 1) {
                System.out.println("You open your study note. It says...");
                System.out.println(exam.getQuestion(questionNum).getHint());
                p.removeStudyNote();
            } else {
                System.out.println("You're too smart for a hint.");
            }
        }
    }

    // Getters and Setters

    public Exam getExam() {
        return this.exam;
    }

    public void setExam(Exam ex) {
        if(ex != null) {
            this.exam = ex;
        } else {
            System.out.println("Exam cannot be null");
        }
        
    }


}
