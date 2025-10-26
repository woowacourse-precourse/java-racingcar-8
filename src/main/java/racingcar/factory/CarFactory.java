package racingcar.factory;

import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.strategy.MoveStrategy;

public final class CarFactory {

    private CarFactory() {
    }

    public static List<Car> createCars(List<String> names, MoveStrategy moveStrategy) {
        return names.stream()
                .map(name -> new Car(name, moveStrategy))
                .toList();
    }
}
