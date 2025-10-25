package racingcar.domain;

import java.util.List;
import racingcar.domain.strategy.MoveStrategy;

public class RacingCars {

    /**
     * 경주에 참여하는 모든 자동차들
     */
    private final List<Car> cars;

    public RacingCars(List<String> names, MoveStrategy moveStrategy) {
        this.cars = names.stream()
                .map(name -> new Car(name, moveStrategy))
                .toList();
    }
}
