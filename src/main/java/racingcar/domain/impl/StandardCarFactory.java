package racingcar.domain.impl;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.Car;
import racingcar.domain.CarFactory;

/**
 * 표준 CarFactory 구현체.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class StandardCarFactory implements CarFactory {

    private final int maxNameLength;

    public StandardCarFactory(int maxNameLength) {
        this.maxNameLength = maxNameLength;
    }

    @Override
    public List<Car> createCarsFromNames(String carNames) {
        return Arrays.stream(carNames.split(","))
                .map(name -> {
                    String trimmedName = name.trim();
                    if (trimmedName.isBlank()) {
                        throw new IllegalArgumentException("자동차 이름은 공백이거나 비어있을 수 없습니다.");
                    }
                    if (trimmedName.length() > maxNameLength) {
                        throw new IllegalArgumentException("자동차 이름은 " + maxNameLength + "자를 초과할 수 없습니다.");
                    }
                    return new Car(trimmedName);
                })
                .toList();
    }
}
