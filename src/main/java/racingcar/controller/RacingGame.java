package racingcar.controller;
import static racingcar.controller.InputVariable.inputCarsName;
import static racingcar.controller.InputVariable.inputTimes;

public class RacingGame {
    public void run(){
        try {
            inputCarsName();
            inputTimes();
            //경주 시작
            //우승자 출력
        } catch (IllegalArgumentException e) {
            System.err.println("[오류 발생] " + e.getMessage());
        }

    }
}
