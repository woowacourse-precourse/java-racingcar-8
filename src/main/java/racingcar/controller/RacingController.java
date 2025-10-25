package racingcar.controller;

import java.util.List;
import racingcar.domain.RacingCars;
import racingcar.domain.Round;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        List<String> carNames = inputView.readCarNames();
        MoveStrategy moveStrategy = new RandomMoveStrategy();
        RacingCars racingCars = new RacingCars(carNames, moveStrategy);

        int tryCount = inputView.readTryCount();
        Round round = new Round(tryCount);

        outputView.printStartMessage();
        for (int i = 0; i < round.value(); i++) {
            racingCars.moveAll();
            outputView.printRoundResult(racingCars);
        }

        List<String> winners = racingCars.findWinners();
        outputView.printWinners(winners);
    }
}
