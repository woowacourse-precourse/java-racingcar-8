package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import racingcar.util.DefaultRandomNumberGenerator;
import racingcar.util.MoveCondition;
import racingcar.util.RandomMoveCondition;
import racingcar.view.RaceTrackPrinter;

public class RacingCarGame {
    private final List<Car> cars = new ArrayList<>();
    private final int attemptCount;
    private final RoundPlayer roundPlayer;
    private final WinnerDecider winnerDecider;

    public RacingCarGame(List<String> carNames, int attemptCount) {
        prepareCars(carNames);
        this.attemptCount = attemptCount;
        MoveCondition moveCondition = new RandomMoveCondition(new DefaultRandomNumberGenerator());
        this.roundPlayer = new RoundPlayer(moveCondition);
        this.winnerDecider = new WinnerDecider();
    }

    public void start() {
        RaceTrackPrinter.printResultHeader();

        for (int i = 0; i < attemptCount; i++) {
            roundPlayer.play(cars);
            RaceTrackPrinter.printRoundProgress(cars);
        }

        List<String> winners = winnerDecider.getWinners(cars);
        RaceTrackPrinter.printWinners(winners);
    }

    private void prepareCars(List<String> carNames) {
        for (String name : carNames) {
            cars.add(new Car(name));
        }
    }
}
