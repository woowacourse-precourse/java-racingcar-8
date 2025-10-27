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

    /**
     * 경주의 한 라운드를 진행한다. 각 자동차는 무작위 값에 따라 전진하거나 멈춘다.
     */
    public void runRound() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            if (randomNumber >= moveThreshold) {
                car.move();
            }
        }
    }

    /**
     * 경주에 참여하는 모든 자동차의 리스트를 반환한다.
     *
     * @return 자동차 리스트
     */
    public List<Car> getCars() {
        return cars;
    }

    /**
     * 현재까지 가장 많이 전진한 자동차들을 찾아 우승자로 반환한다.
     *
     * @return 우승자 자동차들의 리스트
     */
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
