package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarsTest {
    private Cars cars = new Cars();

    @BeforeEach
    void setUp() {
        Driver moveDriver = Vehicle::move;
        Driver stopDriver = Vehicle::stop;

        cars = cars.add(Car.newOf(new Name("John"), moveDriver));
        cars = cars.add(Car.newOf(new Name("Arya"), stopDriver));
    }

    @Test
    void 중복된_차_추가_불가() {
        Car duplicatedCar = Car.newOf(new Name("John"), Vehicle::move);

        assertThatThrownBy(() -> cars.add(duplicatedCar))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 문자변환() {

        assertThat(cars.toString()).contains("John");
        assertThat(cars.toString()).contains("Arya");
    }

}
