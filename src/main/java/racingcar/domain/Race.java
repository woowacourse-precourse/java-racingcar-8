package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

/**
 * 자동차 경주 게임의 한 판을 나타내는 클래스.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class Race {

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    private final List<Car> cars;
    private final int rounds;
    private final int moveThreshold;

    public Race(List<Car> cars, int rounds, int moveThreshold) {
        if (rounds < 1) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상이어야 합니다.");
        }
        this.cars = cars;
        this.rounds = rounds;
        this.moveThreshold = moveThreshold;
    }

    public void runRound() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            if (randomNumber >= moveThreshold) {
                car.move();
            }
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<Car> findWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }
}
