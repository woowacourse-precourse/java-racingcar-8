package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Racers {

    private final List<Car> cars = new ArrayList<>();

    private Racers(List<Car> cars) {
        this.cars.addAll(cars);
    }

    public static Racers of(final List<String> racerNames, MoveStrategy moveStrategy) {
        List<Car> cars = racerNames
                .stream()
                .map(name -> Car.of(name, moveStrategy))
                .toList();
        return new Racers(cars);
    }

    public void signalToMove() {
        cars.forEach(Car::tryMoveForward);
    }

    public List<Car> getCars() {
        return cars;
    }
}
