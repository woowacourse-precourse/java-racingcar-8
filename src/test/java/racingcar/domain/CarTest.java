package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void createCarWithLongName() {
        assertThatThrownBy(() -> new Car("sixsix"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    @DisplayName("자동차 이름이 빈 문자열이면 예외 발생")
    void createCarWithEmptyName() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 값");
    }

    @Test
    @DisplayName("자동차 이름이 null이면 예외 발생")
    void createCarWithNullName() {
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이동 가능 조건이면 위치가 1 증가")
    void moveCarWhenConditionMet() {
        Car car = new Car("pobi");
        MoveStrategy alwaysMove = () -> true;

        car.move(alwaysMove);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("이동 불가 조건이면 위치 변화 없음")
    void notMoveCarWhenConditionNotMet() {
        Car car = new Car("pobi");
        MoveStrategy neverMove = () -> false;

        car.move(neverMove);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("여러 번 이동하면 위치가 누적")
    void moveMultipleTimes() {
        Car car = new Car("pobi");
        MoveStrategy alwaysMove = () -> true;

        car.move(alwaysMove);
        car.move(alwaysMove);
        car.move(alwaysMove);

        assertThat(car.getPosition()).isEqualTo(3);
    }
}
