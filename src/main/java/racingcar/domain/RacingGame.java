package racingcar.domain;

import racingcar.view.OutputView;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int tryCount;

    public RacingGame(List<String> carNames, int tryCount) {
        if (tryCount <= 0) {
            throw new IllegalArgumentException("시도 횟수가 설정되지 않았습니다.");
        }
        this.cars = new Cars(carNames);
        this.tryCount = tryCount;
    }

    public void start() {
        for (int i = 0; i < tryCount; i++) {
            cars.moveAll();
            OutputView.printRoundResult(cars.getRoundStatus());
        }

        List<String> winners = cars.getWinners();
        OutputView.printWinners(winners);
    }
}
