public class StudyRoom extends Room{
    boolean vacant;
    int floor;
    Player player;
    
    public StudyRoom(Player player, int floor) {
         this.player = player;
         this.floor = floor;
    }

    public boolean canStudy() {
        if (player.getHappiness() < 2) {
            System.out.println("Ugh, this study room is occupied.");
            System.out.println("Increase your happiness before studying");
        } else {
            switch (floor) {
                case 1: System.out.println("The study room is empty.");
                case 2: System.out.println("Oh, someone forgot their notes");
                    System.out.println("... bummer, it's for a different class.");
                case 3: System.out.println("You find sheet of paper hidden under a chair...");
                    System.out.println("Looks like a clean set of notes.");
                    System.out.println("Sweet, its for that one class!");
                    player.addStudyNote();
            } 
            System.out.println();
        }
        return vacant;
    }
    // Idea: stack study-buff, pop over time
    public void pushStudy(int times) {
        player.setHappiness(player.getHappiness() - 1);
        
    }

    @Override
    public void displayMessage(Object messageObj) {
        System.out.println(messageObj);
    }

    @Override
    public void runRoom(Player player) {
        // Implement
        canStudy();
        System.out.println("A study Room. Please implement me :(");
    }

}
