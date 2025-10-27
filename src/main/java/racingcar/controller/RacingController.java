package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.CarName;
import racingcar.model.RacingGame;
import racingcar.util.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RacingGame racingGame;

    public RacingController(InputView inputView, OutputView outputView, RacingGame racingGame) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingGame = racingGame;
    }

    public void run() {
        List<String> names = inputView.readCarNames();
        int tryCount = inputView.readTryCount();

        racingGame.initialize(names);

        outputView.printHeader();
        for (int i = 0; i < tryCount; i++) {
            racingGame.playOneRound();
            outputView.printRound(racingGame.getCars());
        }

        List<String> winners = racingGame.findWinners();
        outputView.printWinners(winners);
    }
}
