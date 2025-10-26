package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.RacingGame;
import racingcar.domain.WinnerCalculator;
import racingcar.validator.InputValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        InputValidator inputValidator = new InputValidator();
        WinnerCalculator winnerCalculator = new WinnerCalculator();

        List<String> carNames = inputView.readCarNames();
        inputValidator.validateCarNames(carNames);

        int attemptCount = inputView.readAttemptCount();
        inputValidator.validateAttemptCount(attemptCount);

        Cars cars = new Cars(carNames);
        RacingGame game = new RacingGame(cars, outputView);
        game.play(attemptCount);

        List<String> winners = winnerCalculator.findWinners(cars.getCars());
        outputView.printWinners(winners);
    }
}
