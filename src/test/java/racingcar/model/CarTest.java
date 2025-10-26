package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.vo.CarName;
import racingcar.model.vo.Position;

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
        assertThat(car.position()).isEqualTo(Position.of(1));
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
        assertThat(car.position()).isEqualTo(Position.zero());
    }

    @Test
    @DisplayName("같은 Position이라면 true를 반환한다")
    void isSamePositionTest() {
        // given
        MoveStrategy moveStrategy = () -> true;
        Car carA = Car.of(CarName.of("carA"));
        carA.moveIfPossible(moveStrategy);

        Car carB = Car.of(CarName.of("carB"));
        carB.moveIfPossible(moveStrategy);
        // when
        boolean isSamePosition = carA.isSamePosition(carB.position());
        // then
        assertThat(isSamePosition).isTrue();
    }

    @Test
    @DisplayName("같지 않은 Position이라면 false를 반환한다")
    void isNotSamePositionTest() {
        // given
        MoveStrategy moveStrategy = () -> true;
        Car carA = Car.of(CarName.of("carA"));

        Car carB = Car.of(CarName.of("carB"));
        carB.moveIfPossible(moveStrategy);
        // when
        boolean isSamePosition = carA.isSamePosition(carB.position());
        // then
        assertThat(isSamePosition).isFalse();
    }
}