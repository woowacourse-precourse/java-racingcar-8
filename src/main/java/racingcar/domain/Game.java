package racingcar.domain;

import java.util.List;
import racingcar.policy.MovePolicy;
import racingcar.policy.NumberGenerator;

public class Game {

    private final List<Car> cars;
    private final NumberGenerator numberGenerator;
    private final MovePolicy movePolicy;

    public Game(List<Car> cars, NumberGenerator numberGenerator, MovePolicy movePolicy) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 리스트는 비어있을 수 없습니다.");
        }
        if (numberGenerator == null) {
            throw new IllegalArgumentException("NumberGenerator는 null일 수 없습니다.");
        }
        if (movePolicy == null) {
            throw new IllegalArgumentException("MovePolicy는 null일 수 없습니다.");
        }
        this.cars = cars;
        this.numberGenerator = numberGenerator;
        this.movePolicy = movePolicy;
    }
}
