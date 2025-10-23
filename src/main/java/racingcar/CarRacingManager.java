package racingcar;

import java.util.List;

public class CarRacingManager {

    private final Cars cars;

    public CarRacingManager(List<String> carNames) {
        List<Car> carList = carNames.stream()
                .map(Car::new)
                .toList();
        cars = new Cars(carList);
    }

    public List<Car> getCars() {
        return cars.getCars();
    }
}
