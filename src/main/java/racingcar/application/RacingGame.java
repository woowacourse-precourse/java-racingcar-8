package racingcar.application;

import racingcar.domain.Cars;
import racingcar.observer.RacingObserver;

public class RacingGame {

    private static final int INITIAL_ROUND = 0;
    private final RacingObserver racingObserver;
    private Cars cars;
    private int tryRound;
    private int currentRound;

    public RacingGame(RacingObserver racingObserver) {
        this.racingObserver = racingObserver;
        this.currentRound = INITIAL_ROUND;
    }

    public void play(Cars cars, int tryRound) {
        ready(cars, tryRound);
        start();
        end();
    }

    private void ready(Cars cars, int tryRound) {
        this.cars = cars;
        this.tryRound = tryRound;
        racingObserver.onGameStart();
    }

    private void start() {
        while (tryRound > currentRound) {
            startRound();
            racingObserver.onRoundEnd(cars.getRacingCars());
        }
    }

    private void end() {
        racingObserver.onGameEnd(cars.getWinners());
    }

    private void startRound() {
        cars.race();
        currentRound++;
    }
}
