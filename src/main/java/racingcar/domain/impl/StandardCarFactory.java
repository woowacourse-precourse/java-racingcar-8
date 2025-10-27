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
        String[] names = carNames.split(",");
        for (String name : names) {
            if (name.length() > maxNameLength) {
                throw new IllegalArgumentException("자동차 이름은 " + maxNameLength + "자를 초과할 수 없습니다.");
            }
        }
        // 현재 테스트를 통과시키기 위한 최소한의 구현으로, 아직 Car 객체를 생성하여 반환하지 않습니다.
        return null;
    }
}
