package racingcar.hexagon.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarTest {
    private final Driver mockDriver = Vehicle::move;
    private Car car;

    @BeforeEach
    void setUp() {
        Name name = new Name("John");
        car = Car.of(name, mockDriver);
    }

    @Test
    void 자동차_생성된다() {
        Name name = new Name("John");
        Car car = Car.of(name, mockDriver);

        Name carName = car.getName();
        Distance initialDistance = car.getDistance();

        assertThat(carName).isEqualTo(Name.of("John"));
        assertThat(initialDistance).isEqualTo(Distance.ZERO);
    }

    @Test
    void 자동차_이동한다_이동횟수_오른다() {
        car.move();
        Distance moveCountAfterMove = car.getDistance();

        assertThat(moveCountAfterMove).isEqualTo(new Distance(1));
    }

    @Test
    void 차는_이름으로_식별된다() {
        Name sameName = Name.of("John");
        Car otherCar = Car.of(sameName, mockDriver);

        int carHash = car.hashCode();
        int otherCarHash = otherCar.hashCode();

        assertThat(car).isEqualTo(otherCar);
        assertThat(carHash).isEqualTo(otherCarHash);
    }

    @Test
    void 차는_복사된다_영향을_주지_않는다() {
        car.move();

        Car copied = car.copy();

        car.move();

        assertThat(car.getDistance()).isEqualTo(Distance.of(2));
        assertThat(copied.getDistance()).isEqualTo(new Distance(1));
    }
}
