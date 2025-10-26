package racingcar.controller;
import static racingcar.controller.InputVariable.inputCarsName;
import static racingcar.controller.InputVariable.inputTimes;
import static racingcar.service.RaceStarting.Race;

public class RacingGame {
    public void run(){
        try {
            inputCarsName();
            inputTimes();
            Race();
            //우승자 출력
        } catch (IllegalArgumentException e) {
            System.err.println("[오류 발생] " + e.getMessage());
        }

    }
}
