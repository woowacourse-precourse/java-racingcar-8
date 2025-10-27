package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Cars {
    private final List<Car> carList = new ArrayList<>();

    private Cars() {
    }

    public static Cars createByNames(List<String> carNames) {
        Cars newCars = new Cars();
        for (String carName : carNames) {
            newCars.carList.add(new Car(carName));
        }
        return newCars;
    }

    private static Cars createByCars(List<Car> cars) {
        Cars newCars = new Cars();
        newCars.carList.addAll(cars);
        return newCars;
    }

    public void driveAll() {
        carList.forEach(Car::drive);
    }

    public List<Car> getCarList() {
        return new ArrayList<>(carList);
    }

    public Cars determineWinners() {
        Integer maxPosition = getMaxPosition();

        List<Car> winners = carList.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();

        return Cars.createByCars(winners);
    }

    private Integer getMaxPosition() {
        Optional<Integer> maxPosition = carList.stream()
                .map(Car::getPosition)
                .max(Integer::compareTo);

        return maxPosition.orElseGet(() -> 0);
    }
}
