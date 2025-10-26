package racingcar;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        List<String> carName = Input.getCarName();
        Validator.CarNameValidator(carName);

        int attemptCount = Input.getAttemptCount();
        Validator.AttemptCountValidator(attemptCount);

        Play game = new Play(attemptCount);
        game.start();
    }
}