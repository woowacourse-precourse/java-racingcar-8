package racingcar.domain.racing;

import racingcar.domain.car.Car;
import racingcar.domain.car.CarName;
import racingcar.exception.ErrorMessage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Race {
    private final List<Car> cars;

    private Race(List<Car> cars) {
        this.cars = cars;
    }

    public static Race create(List<CarName> names) {
        validateDuplicate(names);
        List<Car> cars = names.stream()
                .map(name -> Car.create(name.toString()))
                .toList();
        return new Race(cars);
    }

    private static void validateDuplicate(List<CarName> names) {
        Set<String> uniqueNames = new HashSet<>();
        for (CarName name : names) {
            if (!uniqueNames.add(name.toString())) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_RACE_CAR_NAME_DUPLICATE.toString());
            }
        }
    }
}
