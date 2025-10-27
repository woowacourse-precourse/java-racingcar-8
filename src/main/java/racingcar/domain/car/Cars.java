package racingcar.domain.car;

import racingcar.domain.race.Snapshot;
import racingcar.interfaces.adapter.outbound.ErrorMessages;

import java.util.Comparator;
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
        MoveCount maxCount = findMaxCount();
        return cars.stream()
                .filter(car -> car.isMoveCountEqualTo(maxCount))
                .map(Car::getName)
                .toList();
    }

    private MoveCount findMaxCount() {
        return cars.stream()
                .map(Car::getMoveCount)
                .max(Comparator.naturalOrder())
                .orElse(MoveCount.zero());
    }

    private void duplicateValidate(List<Car> cars) {
        Set<Car> duplicateExceptedCars = new HashSet<>(cars);
        if (duplicateExceptedCars.size() != cars.size()) {
            throw new IllegalArgumentException(ErrorMessages.CAR_NAME_DUPLICATE_ERROR.formatObject());
        }
    }
}
