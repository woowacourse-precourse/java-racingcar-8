package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("자동차 전진 조건 테스트")
class CarMoveTest {

    @Test
    @DisplayName("난수 4 이상일 경우 전진")
    void moveWhenRandomNumberIsGreaterThanOrEqualTo4() {
        Car car = new Car("pobi");
        car.moveIfCanAdvance(4);
        assertThat(car.position()).isEqualTo(1);
    }

    @Test
    @DisplayName("난수 3 이하일 경우 멈춤")
    void stopWhenRandomNumberIsLessThan4() {
        Car car = new Car("pobi");
        car.moveIfCanAdvance(3);
        assertThat(car.position()).isEqualTo(0);
    }
}
