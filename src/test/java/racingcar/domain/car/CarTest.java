package racingcar.domain.car;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    @Test
    @DisplayName("자동차 생성 시 이름 검증에 성공한다")
    void shouldCreateCarWithValidName() {
        Car car = Car.of("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isZero();
    }

    @Test
    @DisplayName("자동차 이름이 빈 값이면 예외를 발생시킨다")
    void shouldThrowExceptionWhenNameIsEmpty() {
        assertThatThrownBy(() -> Car.of(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차 이름이 6자 이상이면 예외를 발생시킨다")
    void shouldThrowExceptionWhenNameIsTooLong() {
        assertThatThrownBy(() -> Car.of("longer"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("전진 조건을 만족하면 자동차가 한 칸 이동한다")
    void shouldMoveForwardWhenConditionIsMet() {
        Car c = Car.of("a");
        c.move(5);
        assertThat(c.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("전진 조건을 만족하지 못하면 자동차가 멈춘다")
    void shouldNotMoveWhenConditionIsNotMet() {
        Car c = Car.of("a");
        c.move(1);
        assertThat(c.getPosition()).isZero();
    }
}
