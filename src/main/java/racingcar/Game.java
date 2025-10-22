package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Game {
    private ArrayList<String> winners;
    private ArrayList<Car> entry;
    private int attempts;
    private final int CONDITION = 4;

    //constructor
    public Game(ArrayList<Car> names, int trial ){
        winners = new ArrayList<>();
        entry = names;
        attempts = trial;
    }


    public ArrayList<String> getWinners(){
        return winners;
    }
    public ArrayList<Car> getEntry(){
        return entry;
    }
    public int getAttempts(){
        return attempts;
    }

    // Actual game play
    public void play(){
        //TODO:
        // Actual gameplay
        // save to history hash map
        for(int i = 0 ; i < attempts ; i++){
            for(Car car : entry){
                ArrayList<Boolean> prevHistory = car.getHistory();
                boolean isProceed = random()>=CONDITION;
                prevHistory.add(isProceed); // add boolean to history whether it proceeded or not
                if(isProceed){
                    car.setNumOfProceed(car.getNumOfProceed()+1); // 진행했을 경우 진행도 업데이트
                }
                car.setHistory(prevHistory); // update the history
            }
        }

        findWinner();//find the final winners and store to winners

    }

    private void findWinner(){
        HashMap<String,Integer> winningCounts = new HashMap<>();

        for(Car car: entry) { //find the maximum driving
            winningCounts.put(car.getName(),car.getNumOfProceed());
        }
        int max = Collections.max(winningCounts.entrySet(), Map.Entry.comparingByValue()).getValue();

        for(Car car: entry) {
            if (winningCounts.get(car.getName())>=max) { //update winners here
                winners.add(car.getName());
            }
        }
    }

    private int random() {
        return Randoms.pickNumberInRange(0,9);
    }
}

