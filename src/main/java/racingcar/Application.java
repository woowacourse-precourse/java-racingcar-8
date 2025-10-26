package racingcar;

import racingcar.domain.Cars;
import racingcar.domain.RaceGame;
import racingcar.utils.CarNameValidator;
import racingcar.utils.TryCountValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {

    public static void main(String[] args) {
        start();
    }

    private static void start() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        List<String> carNames = readValidCarNames(inputView);
        int tryCount = readValidTryCount(inputView);

        Cars cars = new Cars(carNames);
        RaceGame game = new RaceGame(cars, tryCount);

        game.startRace(outputView);
    }

    private static List<String> readValidCarNames(InputView inputView) {
        String carNamesInput = inputView.inputCarNames();
        return CarNameValidator.validateAndSplit(carNamesInput);
    }

    private static int readValidTryCount(InputView inputView) {
        String tryCountInput = inputView.inputTryCount();
        return TryCountValidator.validateAndConvert(tryCountInput);
    }
}
