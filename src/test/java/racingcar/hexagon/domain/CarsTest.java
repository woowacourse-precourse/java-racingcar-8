package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.hexagon.domain.Name.of;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarsTest {
    private final Cars cars = new Cars();

    @BeforeEach
    void setUp() {
        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        cars.append(Car.of(of("John"), moveDriver));
        cars.append(Car.of(of("Arya"), stopDriver));

    }

    @Test
    void 중복된_차_추가_불가() {
        Car duplicatedCar = Car.of(of("John"), Vehicle::move);

        assertThatThrownBy(() -> cars.append(duplicatedCar))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
