package racingcar.Model;

import racingcar.View.InputView;

import java.util.ArrayList;
import java.util.List;

// 경주 결과를 저장하는 클래스.
public class RaceResult {

    private final InputView inputView;
    private List<String> winnerList = new ArrayList<>();

    public RaceResult(InputView inputView){
        this.inputView = inputView;
    }

    public void setWinner(Cars cars){
        if (cars.isAllScoreZero()){
            throw new IllegalArgumentException("우승자가 없습니다. (모든 자동차가 출발선에 있습니다.)");
        }
        winnerList = cars.getWinnerList();
    }

    public List<String> getWinnerList(){
        return this.winnerList;
    }

}
