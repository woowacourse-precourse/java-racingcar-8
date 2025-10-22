package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Game {
    private ArrayList<String> winners;
    private ArrayList<String> entry;
    private int attempts;
    private HashMap<String,ArrayList<Boolean>> history;
    private final int condition = 4;

    //constructor
    public Game(ArrayList<String> names, int trial ){
        winners = new ArrayList<>();
        entry = names;
        attempts = trial;
        history = new HashMap<>();
        historySetter();
    }
    private void historySetter(){
        for(String car : entry){ // 더 좋은방법이 있나?
            history.put(car,new ArrayList<Boolean>());
        }
    }

    //getters
    public HashMap<String,ArrayList<Boolean>> getHistory(){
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
        // save to history hash map
        for(int i = 0 ; i < attempts ; i++){
            for(String car : entry){
                ArrayList<Boolean> prevHistory = history.get(car);
                prevHistory.add(random()>=condition); // add true to history if the car proceeded
                history.put(car,prevHistory); // update the history
            }
        }

        findWinner();//find the final winners and store to winners

    }

    private void findWinner(){
        HashMap<String,Integer> winningCounts = new HashMap<>();

        for(String car: entry) { //find the maximum driving
            int num = (int) history.get(car).stream().filter(a -> a).count();
            winningCounts.put(car,num);
        }
        int max = Collections.max(winningCounts.entrySet(), Map.Entry.comparingByValue()).getValue();

        for(String car: entry) {
            if (winningCounts.get(car).equals(max)) { //update winners here
                winners.add(car);
            }
        }
    }

    private int random() {
        return Randoms.pickNumberInRange(0,9);
    }


}

