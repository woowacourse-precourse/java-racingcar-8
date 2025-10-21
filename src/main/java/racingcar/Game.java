package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.ArrayList;

public class Game {
    private List<String> winners;
    private List<String> entry;
    private int attempts;

    //private Dictionary<String,Integer> history;
    public Game(ArrayList<String> names, int trial ){
        winners = new ArrayList<>();
        entry = names;
        attempts = trial;
    }

    private int random() {
        return Randoms.pickNumberInRange(0,10);
    }

     private void print(){

     };
}

