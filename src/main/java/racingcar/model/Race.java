package racingcar.model;

import racingcar.util.NumberGenerator;

import java.util.List;
import java.util.stream.Collectors;

public class Race {
    private final List<Car> cars;
    private final NumberGenerator numberGenerator;

    public Race(List<String> carNames, NumberGenerator numberGenerator) {
        this.cars = createCars(carNames);
        this.numberGenerator = numberGenerator;
    }

    public void raceOnce() {
        cars.forEach(car -> car.moveIfPossible(numberGenerator.next()));
    }

    private List<Car> createCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public List<String> getWinners() {
        int maxPosition = getMaxPosition();
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();
    }

    private int getMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public List<Car> getCars() {
        return cars;
    }
}
