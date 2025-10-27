package racingcar.domain;

import racingcar.strategy.PowerGenerator;

import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> carList;

    public Cars(List<String> names) {
        this.carList = names.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void moveAll(PowerGenerator generator) {
        carList.forEach(car -> car.move(generator.generate()));
    }

    public List<String> findWinners() {
        int maxPosition = findMaxPosition();

        return carList.stream()
                .filter(car -> car.isAt(maxPosition))
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private int findMaxPosition() {
        int maxPosition = 0;
        for (Car car : carList) {
            maxPosition = car.findMaxPosition(maxPosition);
        }
        return maxPosition;
    }

    public List<Car> getCarList() {
        return carList;
    }
}
