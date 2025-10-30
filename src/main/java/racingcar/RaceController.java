package racingcar;

import static racingcar.Validator.validateAttemptCount;
import static racingcar.Validator.validateCarNames;

import java.util.List;

public class RaceController {

    private final InputView inputView;
    private final OutputView outputView;

    public RaceController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        Cars cars = setupCars();
        int attemptCount = getAttemptCount();

        runRace(cars, attemptCount);
        showWinners(cars);
    }

    private Cars setupCars() {
        String carNames = inputView.readCarNames();
        List<String> carEntry = validateCarNames(carNames);
        return Cars.fromNames(carEntry);
    }

    private int getAttemptCount() {
        String attemptCount = inputView.readAttemptCount();
        return validateAttemptCount(attemptCount);
    }

    private void runRace(Cars cars, int count) {
        outputView.printRoundResultHeader();
        for (int i = 0; i < count; i++) {
            cars.moveAll();
            outputView.printRoundResult(cars.getRoundStatus());
        }
    }

    private void showWinners(Cars cars) {
        List<String> winners = cars.findWinnerNames();
        outputView.printWinners(winners);
    }
}
