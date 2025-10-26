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
        car = Car.newOf(name, mockDriver);
    }

    @Test
    void 자동차_생성된다() {
        Name name = new Name("John");
        Car car = Car.newOf(name, mockDriver);

        Name carName = car.name();
        Distance initialDistance = car.distance();

        assertThat(carName).isEqualTo(new Name("John"));
        assertThat(initialDistance).isEqualTo(Distance.ZERO);
    }

    @Test
    void 자동차_이동한다_이동횟수_오른다() {
        Car moved = car.move();
        Distance moveCountAfterMove = moved.distance();

        assertThat(moveCountAfterMove).isEqualTo(new Distance(1));
    }

    @Test
    void 차는_이름으로_식별된다() {
        Name sameName = new Name("John");
        Car otherCar = Car.newOf(sameName, mockDriver);

        int carHash = car.hashCode();
        int otherCarHash = otherCar.hashCode();

        assertThat(car).isEqualTo(otherCar);
        assertThat(carHash).isEqualTo(otherCarHash);
    }

    @Test
    void 차는_복사된다_영향을_주지_않는다() {
        Car movedCar = car.move();

        Car twiceMoved = movedCar.move();

        assertThat(twiceMoved.distance()).isEqualTo(new Distance(2));
        assertThat(movedCar.distance()).isEqualTo(new Distance(1));
    }
}
