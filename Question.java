import java.util.ArrayList;

public class Question {
    // The written question
    private String questionText;
    private String id;
    private int numOptions;
    private String hint;
    private ArrayList<String> answers;
    

    // the correct answer
    private int correctAnswer;

    // Constructors

    /**
     * The constructor that initializes all isntance properties as specified
     * @param quest The question to be asked
     * @param id The question ID
     * @param correct The correct answer number (starting at 1)
     * @param h The study note hint
     */
    public Question(String quest, String id, int correct, String h) {
        this.id = id;
        setQuestiontext(quest);
        // Call method to add answer options
        this.answers = new ArrayList<String>();
        setCorrectAnswer(correct);
        setHint(h);
    }

    /**
     * The empty constructor
     */
    public Question(int id) {
        this("", "", 1, "");
    }

    // Methods
    /**    
     * Gives a formatted String of the Question in the following format:
     * Question
     * 1. Answer1
     * 2. Answer2
     * 3. Answer3 etc.
     * @return the formatted String
     */
    @Override
    public String toString() {
        String str = this.getQuestionText();
        int num = 1;
        for (String stri : answers) {
            str += String.format("\n%d. %s ", num, stri);
            num++;
        }
        return str;
    }

    /**
     * Answer the question and check whetehr it is correct
     * @param answerNum The proposed answer to the question
     * @return If the answer was corrrect
     */
    public boolean answerQuestion(int answerNum) {
        return correctAnswer == this.getCorrectAnswer();
    }

    // Gettters and Setters

    public String getQuestionText() {
        return this.questionText;
    }

    public void setQuestiontext(String s) {
        this.questionText = s;
    }

    public void addAnswerOption(String quest) {
        this.answers.add(quest);
        this.numOptions++;
    }

    public void removeAnswerOption(String quest) {
        this.answers.remove(quest);
        this.numOptions--;
    }

    public int getCorrectAnswer() {
        return this.correctAnswer;
    }

    public void setCorrectAnswer(int answer) {
        // // Only allow valid answer options 
        // this.correctAnswer = answer;
        // Only allow valid answer options 
        if(answer > 0 && answer < this.answers.size()) {
            this.correctAnswer = answer;
        } else {
            // Default
            this.correctAnswer = 1;
        }
    }


    // Get by answer number, not index
    public String getAnswerOption(int num) {
        return this.answers.get(num - 1);
    }

    public int getNumOptions() {
        return this.numOptions;
    }

    public String getID() {
        return this.id;
    }

    public String getHint() {
        return this.hint;
    }

    public void setHint(String h) {
        this.hint = h;
    }

}
