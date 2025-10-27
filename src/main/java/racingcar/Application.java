package racingcar;

import java.util.List;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        List<String> carName = Input.getCarName();
        Validator.CarNameValidator(carName);

        int attemptCount = Input.getAttemptCount();
        Validator.AttemptCountValidator(attemptCount);

        Play game = new Play(carName, attemptCount);
        Map<String, Integer> carMap = game.moveForward();

        Output result = new Output(carMap);
        result.finalResult();
    }
}