package racingcar.domain;

import racingcar.utils.RandomGenerator;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> carNames) {
        if (carNames == null || carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록이 비어 있습니다.");
        }
        this.cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
    }

    public void moveAll() {
        for (Car car : cars) {
            int random = RandomGenerator.generate();
            car.move(random);
        }
    }

    public List<String> getRoundStatus() {
        return cars.stream()
                .map(Car::getName)
                .map(this::formatStatus)
                .collect(Collectors.toList());
    }

    private String formatStatus(String name) {
        Car car = cars.stream()
                .filter(c -> c.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("자동차 정보를 찾을 수 없습니다."));
        return name + " : " + "-".repeat(car.getPosition());
    }

    public List<Car> getCars() {
        return cars;
    }
}
