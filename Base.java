import java.util.*;

public class Base {
    protected static LinkedList<ArrayList<Room>> floorPath;
    protected static Player myPlayer;
    private static ArrayList<Integer> randomness = new ArrayList<Integer>();

    public static void reset(){
        floorPath = new LinkedList<ArrayList<Room>>();
        myPlayer = new Player(false);
    }

    public static ArrayList<Room> addFloor(){
        ArrayList<Room> floor = new ArrayList<Room>();

        for(int i = 0; i < 3; i++){
            floor.add(roomChoice(pullRandom()));
        }

        floorPath.add(floor);

        return floor;

    }



    private static int random(int amount){
        return (int)Math.floor(Math.random() * amount);
    }

    
    private static Room roomChoice(int i){
        //if(i == 3){return new RewardRoom();}
        if(i == 0){return new PuzzleRoom();}
        if(i == 1){return new CombatRoom();}
        if(i == 2){return new StudyRoom();}
        if(i == 3){return new BossRoom();}
        return null;
    }
    


    private static int pullRandom(){
        if(randomness.size() <= 0){
            createNewRandom();
        }
        return randomness.remove(random(randomness.size()));
    }

    /*
    0 - Puzzle
    1 - Combat
    2 - Study
    3 - Reward

     */
    private static void createNewRandom(){
        for(int i = 0; i < 40; i++){
            randomness.add(0);
        }
        for(int i = 0; i < 40; i++){
            randomness.add(1);
        }
        for(int i = 0; i < 15; i++){
            randomness.add(2);
        }
        for(int i = 0; i < 5; i++){
            randomness.add(3);
        }
    }
}
