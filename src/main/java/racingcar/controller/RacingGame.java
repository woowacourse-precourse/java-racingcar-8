package racingcar.controller;

import racingcar.domain.Cars;
import racingcar.view.OutputView;
import racingcar.strategy.PowerGenerator;
import racingcar.strategy.RandomPowerGenerator;

import java.util.Arrays;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int tryCount;
    private final PowerGenerator powerGenerator;

    public RacingGame(String[] carNames, int tryCount) {
        this.cars = new Cars(Arrays.asList(carNames));
        this.tryCount = tryCount;
        this.powerGenerator = new RandomPowerGenerator();
    }

    public void run() {
        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll(powerGenerator);
            OutputView.printRoundResult(cars);
        }

        List<String> winners = cars.findWinners();
        OutputView.printWinners(winners);
    }
}
