package racingcar;

import java.util.List;
import racingcar.strategy.MovementStrategy;
import racingcar.validator.CarNameValidator;
import racingcar.validator.TryCountValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
    private final MovementStrategy movementStrategy;

    public RacingController(MovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public void start() {
        List<String> carNames = getValidCarNames();
        int tryCount = getValidTryCount();

        RacingGame game = new RacingGame(carNames, tryCount, movementStrategy);

        runRace(game);

        List<String> winners = game.findWinners();
        OutputView.printWinners(winners);
    }

    private List<String> getValidCarNames() {
        String input = InputView.readCarNames();
        return CarNameValidator.validateAndParseCarNames(input);
    }

    private int getValidTryCount() {
        String input = InputView.readTryCount();
        return TryCountValidator.validateAndParseTryCount(input);
    }

    private void runRace(RacingGame game) {
        OutputView.printExecutionResult();

        while (!game.isFinished()) {
            game.race();
            OutputView.printRaceResult(game.getCarNames(), game.getCurrentPositions());
        }
    }
}