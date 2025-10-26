package racingcar;

import racingcar.domain.Cars;
import racingcar.validator.InputValidator;
import racingcar.view.InputView;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        InputValidator inputValidator = new InputValidator();

        List<String> carNames = inputView.readCarNames();
        inputValidator.validateCarNames(carNames);

        int attemptCount = inputView.readAttemptCount();
        inputValidator.validateAttemptCount(attemptCount);

        Cars cars = new Cars(carNames);
    }
}
