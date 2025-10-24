package racingcar;

import java.util.List;
import racingcar.domain.RacingCarGame;
import racingcar.input.AttemptCountValidator;
import racingcar.input.CarNameValidator;
import racingcar.input.Input;
import racingcar.view.RacingCarGameWinnerPrinter;

public class Application {
    public static void main(String[] args) {
        List<String> carNames = Input.readCarNames();
        carNames.forEach(CarNameValidator::validateLength);
        CarNameValidator.validateDuplicate(carNames);

        int attemptCount = Input.readAttemptCount();
        AttemptCountValidator.validate(attemptCount);
        System.out.println();

        RacingCarGame game = new RacingCarGame(carNames, attemptCount);
        game.play();
        RacingCarGameWinnerPrinter.printWinners(game.getWinners());

        System.out.println(carNames);
        System.out.println(attemptCount);
    }
}
