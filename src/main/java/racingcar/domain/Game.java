package racingcar.domain;

import java.util.List;
import racingcar.policy.MovePolicy;
import racingcar.policy.NumberGenerator;

public class Game {

    private final List<Car> cars;
    private final NumberGenerator numberGenerator;
    private final MovePolicy movePolicy;

    public Game(List<Car> cars, NumberGenerator numberGenerator, MovePolicy movePolicy) {
        this.cars = cars;
        this.numberGenerator = numberGenerator;
        this.movePolicy = movePolicy;
    }
}
