package racingcar.domain.car;

import java.util.List;
import java.util.function.IntSupplier;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void move(MovePolicy movePolicy, IntSupplier supplier) {
        cars.stream()
                .filter(x -> movePolicy.canMove(supplier.getAsInt()))
                .forEach(Car::move);
    }

    public List<Snapshot> snapshot() {
        return cars.stream()
                .map(car -> new Snapshot(car.name(), car.moveCount()))
                .toList();
    }
    public List<String> winners() {
        int maxCount = cars.stream().mapToInt(Car::moveCount).max().orElse(0);
        return cars.stream()
                .filter(car -> car.moveCount() == maxCount)
                .map(Car::name)
                .toList();
    }
}
