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
        String carNames = inputView.readCarNames();
        String attemptCount = inputView.readAttemptCount();

        List<String> carEntry = validateCarNames(carNames);
        int count = validateAttemptCount(attemptCount);

        Cars cars = Cars.fromNames(carEntry);
        outputView.printRoundResultHeader();

        for (int i = 0; i < count; i++) {
            cars.moveAll();
            List<String> roundStatus = cars.getRoundStatus();
            outputView.printRoundResult(roundStatus);
        }

        List<String> winners = cars.findWinnerNames();
        outputView.printWinners(winners);
    }
}
