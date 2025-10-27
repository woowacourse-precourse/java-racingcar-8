package racingcar;

import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final Attempts attempts;

    public RacingGame(Cars cars, Attempts attempts) {
        this.cars = cars;
        this.attempts = attempts;
    }

    public void play(MoveCondition moveCondition) {
        for (int i = 0; i < attempts.getValue(); i++) {
            playRound(moveCondition);
        }
    }

    public void playRound(MoveCondition moveCondition) {
        cars.moveAll(moveCondition);
    }

    public List<String> getWinners() {
        return cars.getWinners();
    }
}
