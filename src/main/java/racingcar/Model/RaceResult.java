package racingcar.Model;

import racingcar.View.InputView;

import java.util.ArrayList;
import java.util.List;

// 경주 결과를 저장하는 클래스.
public class RaceResult {

    private List<String> winnerList = new ArrayList<>();

    public RaceResult(Cars cars){
        doExceptionHandling(cars);
        winnerList = cars.getWinnerList();
    }

    private void doExceptionHandling(Cars cars){
        isAllScoreZero(cars);
    }

    private void isAllScoreZero(Cars cars){
        if (cars.isAllScoreZero()){
            throw new IllegalArgumentException("우승자가 없습니다. (모든 자동차가 출발선에 있습니다.)");
        }
    }

    public List<String> getWinnerList(){
        return this.winnerList;
    }

}
