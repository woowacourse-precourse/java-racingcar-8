package racingcar;

import java.util.Arrays;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int tryCount;

    public RacingGame(String[] carNames, int tryCount) {
        this.cars = new Cars(Arrays.asList(carNames));
        this.tryCount = tryCount;
    }

    public void run() {
        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll();
            OutputView.printRoundResult(cars);
        }

        List<String> winners = cars.findWinners();
        OutputView.printWinners(winners);
    }
}
