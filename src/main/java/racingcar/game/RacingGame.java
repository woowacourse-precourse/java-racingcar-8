package racingcar.game;

import racingcar.domain.Cars;
import racingcar.domain.MovePolicy;
import racingcar.view.ResultView;

public class RacingGame {

    private final Cars cars;
    private final MovePolicy policy;
    private final int tryCount;

    public RacingGame(Cars cars, MovePolicy policy, int tryCount) {
        this.cars = cars;
        this.policy = policy;
        this.tryCount = tryCount;
    }

    public void play() {
        ResultView.printRunHeader();
        int i = 0;
        while (i < tryCount) {
            cars.advanceAll(policy);
            ResultView.printRound(cars);
            i++;
        }
        ResultView.printWinners(cars.winnerNames());
    }
}
