package racingcar.domain;

import java.util.List;

public class Racing {
    private final List<Car> cars;

    public Racing(List<String> names) {
        this.cars = names.stream().map(Car::new).toList();
    }

    public void moveAll() {
        cars.forEach(Car::move);
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<String> findWinner() {
        int max = cars.stream().mapToInt(Car::getPosition).max().orElse(0);
        return cars.stream().filter(c -> c.getPosition() == max).map(Car::getName).toList();
    }
}
