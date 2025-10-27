package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

class CarTest {
    @Test
    @DisplayName("이름이 1~5자 범위를 벗어나면 예외 발생")
    void invalidCarNameThrowsException() {
        // given & when & then
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Car("pobicar")) // 6자
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백 또는 빈 문자열 이름일 경우 예외 발생")
    void blankOrEmptyNameThrowsException() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");

        assertThatThrownBy(() -> new Car("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");
    }

    @Test
    @DisplayName("move() 호출 시 position이 1 증가하는지 확인")
    void moveIncrementsPositionWhenCanMove() {
        Car car = new Car("pobi");

        MoveStrategy alwaysMove = () -> true;

        car.move(alwaysMove);

        assertThat(car.getPosition()).isEqualTo(1);
    }
}