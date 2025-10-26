package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.vo.CarName;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {
    @Test
    @DisplayName("moveIfPossible 이동할 수 있는 조건이라면 차량의 위치가 증가한다")
    void carAlwaysMoveTest() {
        // given
        Car car = Car.of(CarName.of("car"));
        MoveStrategy moveStrategy = () -> true;
        // when
        car.moveIfPossible(moveStrategy);

        // then
        assertThat(car.position().value()).isEqualTo(1);
    }

    @Test
    @DisplayName("moveIfPossible 이동할 수 없는 조건이라면 차량의 위치가 고정이다")
    void carNeverMoveTest() {
        // given
        Car car = Car.of(CarName.of("car"));
        MoveStrategy moveStrategy = () -> false;
        // when
        car.moveIfPossible(moveStrategy);

        // then
        assertThat(car.position().value()).isEqualTo(0);
    }
}