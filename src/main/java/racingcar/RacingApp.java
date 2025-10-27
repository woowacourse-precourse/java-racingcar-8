package racingcar;

import racingcar.domain.Cars;
import racingcar.policy.RandomMovePolicy;
import racingcar.view.InputView;
import racingcar.game.RacingGame;

public class RacingApp {

    public void run() {
        String[] names = InputView.readCarNames();
        int tryCount = InputView.readTryCount();

        Cars cars = new Cars(names);
        RacingGame game = new RacingGame(cars, new RandomMovePolicy(), tryCount);
        game.play();
    }
}
