package racingcar.view;

import racingcar.domain.Cars;
import racingcar.domain.RaceResult;

public class OutputView {
    private static final String RESULT_HEADER = "실행 결과";
    
    public void printResultHeader() {
        System.out.println();
        System.out.println(RESULT_HEADER);
    }
    
    public void printRoundResult(Cars cars) {
        System.out.println(cars.toString());
        System.out.println();
    }
    
    public void printFinalResult(RaceResult result) {
        System.out.println(result.toString());
    }
}
