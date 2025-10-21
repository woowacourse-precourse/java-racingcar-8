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

    public List<Car> getCars() {
        return cars;
    }
}
