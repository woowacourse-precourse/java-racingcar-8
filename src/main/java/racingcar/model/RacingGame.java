package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final Cars cars;
    private final int attempts;
    private final List<List<Car>> roundSnapshots = new ArrayList<>();

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;

    public RacingGame(Cars cars, int attempts) {
        if (attempts <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
        this.cars = cars;
        this.attempts = attempts;
    }

    public void play() {
        for (int i = 0; i < attempts; i++) {
            playOnce();
            saveSnapshot();
        }
    }

    private void playOnce() {
        for (Car c : cars.getAll()) {
            int r = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            if (r >= MOVE_THRESHOLD) {
                c.move();
            }
        }
    }

    private void saveSnapshot() {
        List<Car> snapshot = new ArrayList<>();
        for (Car c : cars.getAll()) {
            Car copy = new Car(c.getName());
            for (int i = 0; i < c.getPosition(); i++) copy.move();
            snapshot.add(copy);
        }
        roundSnapshots.add(snapshot);
    }

    public List<List<Car>> getRoundSnapshots() {
        return new ArrayList<>(roundSnapshots);
    }

    public List<String> getWinners() {
        return cars.findWinnerNames();
    }
}
