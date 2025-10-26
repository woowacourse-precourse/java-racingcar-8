package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.view.OutputView;

public class RacingGame {
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;

    private final Cars cars;
    private final OutputView outputView;

    public RacingGame(Cars cars, OutputView outputView) {
        this.cars = cars;
        this.outputView = outputView;
    }

    public void play(int attemptCount) {
        outputView.printResultHeader();
        for (int i = 0; i < attemptCount; i++) {
            playRound();
            outputView.printRoundResult(cars.getCars());
        }
    }

    public void playRound() {
        for (Car car : cars.getCars()) {
            int randomValue = generateRandomValue();
            car.move(randomValue);
        }
    }

    private int generateRandomValue() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }

    public Cars getCars() {
        return cars;
    }
}

