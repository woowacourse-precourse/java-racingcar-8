package racingcar;

import racingcar.service.RacingGame;
import racingcar.view.InputView;

// 입력 -> 로직 실행 -> 결과 출력

public class Application {
    public static void main(String[] args) {
        try {
            String namesLine = InputView.readNames();

            int attemps = InputView.readAttemptCount();

            new RacingGame().start(namesLine, attemps);
        } catch (IllegalArgumentException e){
            throw e;
        }
    }
}
