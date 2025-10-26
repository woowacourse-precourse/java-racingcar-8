package racingcar.domain.car;

import racingcar.domain.race.Snapshot;
import racingcar.interfaces.adapter.outbound.ErrorMessages;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    private Cars(List<Car> cars) {
        duplicateValidate(cars);
        this.cars = cars;
    }
    public static Cars fromNames(List<Name> namesData) {
        return namesData.stream()
                .map(Car::new)
                .collect(Collectors.collectingAndThen(Collectors.toList(), Cars::new));
    }

    public void move(MovePolicy movePolicy, IntSupplier supplier) {
        cars.stream()
                .filter(x -> movePolicy.canMove(supplier.getAsInt()))
                .forEach(Car::move);
    }

    public List<Snapshot> snapshot() {
        return cars.stream()
                .map(car -> new Snapshot(car.getName(), car.getMoveCount()))
                .toList();
    }

    public List<Name> winners() {
        int maxCount = calculateMaxCount();
        return cars.stream()
                .filter(car -> car.getMoveCount().getCount() == maxCount)
                .map(Car::getName)
                .toList();
    }

    private int calculateMaxCount() {
        return cars.stream()
                .map(Car::getMoveCount)
                .mapToInt(MoveCount::getCount)
                .max()
                .orElse(0);
    }

    private void duplicateValidate(List<Car> cars) {
        Set<Car> duplicateExceptedCars = new HashSet<>(cars);
        if (duplicateExceptedCars.size() != cars.size()) {
            throw new IllegalArgumentException(ErrorMessages.CAR_NAME_DUPLICATE_ERROR.formatObject());
        }
    }
}
