package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;

public class Game {
    private ArrayList<String> winners;
    private ArrayList<String> entry;
    private int attempts;
    private HashMap<String,ArrayList<Integer>> history;

    //constructor
    public Game(ArrayList<String> names, int trial ){
        winners = new ArrayList<>();
        entry = names;
        attempts = trial;
        history = new HashMap<>();
        historySetter();
    }
    private void historySetter(){
        //TODO: initialize history field based on entry
        for(String car : entry){ // 더 좋은방법이 있나?
            history.put(car,new ArrayList<Integer>());
        }
    }

    //getters
    public HashMap<String,ArrayList<Integer>> getHistory(){
        return history;
    }
    public ArrayList<String> getWinners(){
        return winners;
    }
    public ArrayList<String> getEntry(){
        return entry;
    }

    // Actual game play
    private void play(){
        //TODO:
        // Actual gameplay
        // save to history(dictionary)
    }


    private int random() {
        return Randoms.pickNumberInRange(0,10);
    }


}

