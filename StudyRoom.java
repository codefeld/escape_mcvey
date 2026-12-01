public class StudyRoom extends Room{
    // int floor;
    // Player player;
    
    public StudyRoom(Player player, int floor) {
        //  this.player = player;
        //  this.floor = floor;
    }

    public StudyRoom() {

    }

    private boolean canStudy(Player player) {
        if (player.getHappiness() < 2) {
            System.out.println("Ugh, this study room is occupied.");
            System.out.println("(Increase your happiness before studying)");
            return false;
        } else {
            // switch (floor) {
            //     case 1: System.out.println("The study room is empty.");
            //     case 2: System.out.println("Oh, someone forgot their notes");
            //         System.out.println("... bummer, it's for a different class.");
            //     case 3: System.out.println("You find sheet of paper hidden under a chair...");
            //         System.out.println("Looks like a clean set of notes.");
            //         System.out.println("Sweet, its for that one class!");
            //         player.addStudyNote();
            // } 
            System.out.println("The study room is empty.");
            System.out.println();
        } 

        System.out.println("You're in a study room. Would you like to study?");
        System.out.println("Type 1 for yes and 2 for no: ");
        int choice = PlayerInput.makeChoice(2);
        if(choice == 1) {
            return true;
        }
        return false;
    }

    private void study(Player player) {
        System.out.println("Studying....");
        System.out.println("(-1 happiness)");
        player.setHappiness(player.getHappiness() - 1);
        player.addStudyNote();
        player.addStudyNote();
        System.out.println("Done! ");
    }

    @Override
    public void displayMessage(Object messageObj) {
        System.out.println(messageObj);
    }

    @Override
    public void runRoom(Player player) {
        System.out.println("|-----------------------------------|");


        if (canStudy(player)) {
            study(player);
        }
        System.out.println("You exit the study room, into McVey.");
    }

}
