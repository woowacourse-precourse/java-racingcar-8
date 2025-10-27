package racingcar.domain;

import java.util.List;

/**
 * 자동차 경주 게임의 한 판을 나타내는 클래스.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class Race {

    private final List<Car> cars;
    private final int rounds;

    public Race(List<Car> cars, int rounds) {
        if (rounds < 1) {
            throw new IllegalArgumentException("시도할 횟수는 1 이상이어야 합니다.");
        }
        this.cars = cars;
        this.rounds = rounds;
    }
}
