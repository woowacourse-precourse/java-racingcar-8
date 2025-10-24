package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


class CarTest {

    @Test
    @DisplayName("move() 호출 시 이동 거리가 1 증가한다")
    void moveIncreasesDistanceByOne() {
        Car car = Car.of("crong");

        car.move();

        assertThat(car.getDistance()).isEqualTo(1);
    }

    @Test
    @DisplayName("동일한 이름을 가진 Car 객체는 equals()에서 동일하다고 판단한다")
    void equalsBasedOnName() {
        Car car1 = Car.of("pobi");
        Car car2 = Car.of("pobi");

        assertThat(car1).isEqualTo(car2);
        assertThat(car1.hashCode()).isEqualTo(car2.hashCode());
    }

    @Test
    @DisplayName("이름이 다른 Car 객체는 서로 다른 것으로 판단한다")
    void notEqualsWhenNameIsDifferent() {
        Car car1 = Car.of("pobi");
        Car car2 = Car.of("crong");

        assertThat(car1).isNotEqualTo(car2);
    }

    @Test
    @DisplayName("toString()은 Car 이름을 반환한다")
    void toStringReturnsName() {
        Car car = Car.of("honux");

        assertThat(car.toString()).isEqualTo("honux");
    }

}
