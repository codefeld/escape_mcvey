import java.util.ArrayList;
import java.util.Scanner;
import java.lang.Math;

public class PuzzleRoom extends Room {

	// Instance Properties
	private ArrayList<PuzzleOption> allOptions = new ArrayList<>();
	private ArrayList<PuzzleOption> scenarioOptions = new ArrayList<>();

	// Abstract Methods
	@Override
	public void displayMessage(Object messageObj) {
		System.out.println(messageObj);
	}

	public void addAllOption(PuzzleOption externalOption) {
		this.allOptions.add(externalOption);
	}

	public void addScenarioOption(PuzzleOption externalOption) {
		this.scenarioOptions.add(externalOption);
	}

	public PuzzleOption getScenarioOption(int index) {
		return this.scenarioOptions.get(index);
	}

	public PuzzleRoom() {
		PuzzleOption option1 = new PuzzleOption();
		option1.setName("Brick Street");
		option1.setTaskDesc("Go to Brick Street and party for the rest of the night");
		option1.setHappinessFactor(1);
		option1.setGpaFactor(-0.5);
		option1.setResolveMessage("You spend the night at Brick Street and have a great time with your friends.\\nHowever that morning, as a result of your hangover, you forgot some of the knowledge you learned in class (and some of the freaky stuff you did last night too...).");
		addAllOption(option1);

		PuzzleOption option2 = new PuzzleOption();
		option2.setName("Computer Science Club");
		option2.setTaskDesc("Attend the weekly meeting for Computer Science Club");
		option2.setHappinessFactor(1);
		option2.setGpaFactor(0.5);
		option2.setResolveMessage("You attend the weekly meeting for Computer Science Club.\\nYou got to spend time with your friends there AND learned a thing or two about computers that could help you in your classes!");
		addAllOption(option2);

		PuzzleOption option3 = new PuzzleOption();
		option3.setName("All-Nighter");
		option3.setTaskDesc("Pull an all-nighter working on your Software Engineering Project");
		option3.setHappinessFactor(-2);
		option3.setGpaFactor(1);
		option3.setResolveMessage("You spend the entire night working on your Software Engineering project.\\nYou worked so much that you finished the entire thing! However, you are extremely sleep-deprived and are feeling a bit grouchier than normal…");
		addAllOption(option3);

		PuzzleOption option4 = new PuzzleOption();
		option4.setName("Attend CSE 201 Lecture");
		option4.setTaskDesc("Spend the next two hours in your CSE 201 class");
		option4.setHappinessFactor(-1);
		option4.setGpaFactor(0.5);
		option4.setResolveMessage("You attend your CSE 201 class.\\nHowever, despite learning some good coding practices, you almost crash out from how BORING the material was.");
		addAllOption(option4);

		PuzzleOption option5 = new PuzzleOption();
		option5.setName("Sleep");
		option5.setTaskDesc("Get some extra sleep for the day");
		option5.setHappinessFactor(1);
		option5.setGpaFactor(-1);
		option5.setResolveMessage("You decide to sleep in a little longer than normal today.\\nYou feel so rested that you could take a 3-hour long exam now! However, it seems as though you slept through said exam for CSE 201…");
		addAllOption(option5);

		PuzzleOption option6 = new PuzzleOption();
		option6.setName("Office Hours");
		option6.setTaskDesc("Attend Professor Borror's office hours for extra help");
		option6.setHappinessFactor(-1);
		option6.setGpaFactor(0.5);
		option6.setResolveMessage("You go out of your way to attend office hours.\\nYou gain some invaluable advice that will go a long way to help in your academics. However, Professor Boring… I mean Borror… had a bit of a dry personality today.");
		addAllOption(option6);

		PuzzleOption option7 = new PuzzleOption();
		option7.setName("Presentation");
		option7.setTaskDesc("Present your CSE 201 project to your class");
		option7.setHappinessFactor(-1);
		option7.setGpaFactor(0.5);
		option7.setResolveMessage("You successfully present your CSE 201 project to the class.\nWhile you did well on your presentation, the topic was unfortunately about UML diagrams, and it was so mundane you almost fell asleep…");
		addAllOption(option7);
	}

	@Override
	public void runRoom(Player player) {
		System.out.println("|-----------------------------------|");

		int randomNum1 = (int)(Math.random() * allOptions.size());
		PuzzleOption scenarioOption1 = allOptions.get(randomNum1);
		allOptions.remove(randomNum1);
		addScenarioOption(scenarioOption1);
		int randomNum2 = (int)(Math.random() * allOptions.size());
		PuzzleOption scenarioOption2 = allOptions.get(randomNum2);
		allOptions.remove(randomNum2);
		addScenarioOption(scenarioOption2);

		System.out.println("You have just entered the puzzle room.");
		System.out.println("It looks as though you have two options you can select from.");
		System.out.println("You must choose what to do wisely...");
		System.out.println("1) " + scenarioOption1.getTaskDesc());
		System.out.println("2) " + scenarioOption2.getTaskDesc());
		System.out.println("Select the number of the option that fits your destiny: ");
		int userSelection = PlayerInput.makeChoice(2);
		PuzzleOption selectedOption = getScenarioOption(userSelection - 1);
		System.out.println("You have chosen Option " + Integer.toString(userSelection) + ".");
		selectedOption.resolveOption(player);
		System.out.println("Good job in this room. Let's see if you made the right call...");
	}
}
