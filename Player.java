public class Player {
    protected double gpa;
    protected int happiness;
    protected double creditHours;
    protected int studyNotes;

    public Player(boolean isHard){
        int ifHard = isHard?2:1;
        this.setCreditHours(0);
        this.setGpa(3.5 / ifHard);
        this.setHappiness(6 / ifHard);
    }

    

    // GETTERS AND SETTERS

    public double getGpa(){return this.gpa;}
    public void setGpa(double gpa){
        if(gpa < 0){this.gpa = 0;}
        if (gpa > 4){this.gpa = 4;}
        else{this.gpa = gpa;}
    }

    public int getHappiness(){return this.happiness;}
    public void setHappiness(int happiness){
        this.happiness = happiness;

        if(this.happiness <0){this.happiness = 0;}
    }

    public double getCreditHours(){return this.creditHours;}
    public void setCreditHours(double creditHours){
        this.creditHours = creditHours;
        if(this.creditHours < 0){this.creditHours = 0;}
    }

    public void addStudyNote() {
        studyNotes++;
        System.out.println("(+1 study note)");
    }

    public boolean removeStudyNote() {
        if (studyNotes == 0) {
            System.out.println("You're out of study notes.");
            return false;
        }
        studyNotes--;
        System.out.println("(-1 study note.)");
        return true;
    }

    public int getStudyNotes(boolean withMessage) {
        if (withMessage) {
            System.out.println("You have " + studyNotes + " study notes remaining.");
        }
        return studyNotes;
    }

    public void displayStats() {
        System.out.println("//-----------------------\\\\");
        System.out.println("You're hanging in there!");
        String str = String.format("GPA: %.2f\nHappiness: %d\nCreditHours: %f\nStudy Notes: %d", this.getGpa(), this.getHappiness(), this.creditHours, this.studyNotes);
        System.out.println(str);
        System.out.println("\\\\-----------------------//");
    }
}
