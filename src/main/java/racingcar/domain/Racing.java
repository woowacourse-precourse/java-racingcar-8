package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.util.NumberGenerator;

public class Racing {
    private final List<Car> cars;
    private final NumberGenerator numberGenerator;

    public Racing(List<String> carNames, NumberGenerator numberGenerator) {
        this.cars = carNames.stream()
                .map(Car::new)
                .collect(Collectors.toList());
        this.numberGenerator = numberGenerator;
    }

    public void race() {
        for (Car car : cars) {
            car.move(numberGenerator.generate());
        }
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}

