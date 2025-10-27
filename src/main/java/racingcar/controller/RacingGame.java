package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.MoveDecider;
import racingcar.domain.RandomMoveDecider;
import racingcar.domain.AttemptCount;
import racingcar.presenter.RacingPresenter;
import racingcar.view.Inputview;
import racingcar.view.Outputview;

import java.util.List;

public class RacingGame {
    private final int RANDOM_MIN = 0;
    private final int RANDOM_MAX = 9;
    private final int MOVEABLE_NUMBER = 4;

    private Cars cars;
    private final Inputview inputview;
    private final Outputview outputview;
    private final RacingPresenter presenter = new RacingPresenter();

    public RacingGame(Inputview inputview, Outputview outputview) {
        this.inputview = inputview;
        this.outputview = outputview;
    }

    public void run() {
        startGame();
        gameProcess();
        winner();
    }

    public void startGame() {
        outputview.printCarNameInputGuide();
        String carNamesLine = inputview.readCarNamesLine();
        this.cars = Cars.fromCommaSeparated(carNamesLine);
    }

    public void gameProcess() {
        outputview.printAttemptCountPrompt();
        String rawCount = inputview.readAttemptCountLine();
        int count = AttemptCount.from(rawCount).value();

        outputview.printExecutionResultHeader();

        MoveDecider decider = new RandomMoveDecider(RANDOM_MIN, RANDOM_MAX, MOVEABLE_NUMBER);
        for (int i = 0; i < count; i++) {
            playOneRound(decider);
        }
    }

    private void playOneRound(MoveDecider decider){
        cars.moveOnce(decider);
        for (Car car : cars.values()) {
            outputview.printLine(presenter.formatProgressLine(car));
        }
        outputview.printEmptyLine();
    }

    public void winner() {
        List<Car> winners = cars.winners();
        String names = presenter.formatWinnersNames(winners);
        outputview.printWinners(names);
    }
}
