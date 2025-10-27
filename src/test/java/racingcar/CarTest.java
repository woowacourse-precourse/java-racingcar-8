package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("유효한 이름(1~5자)으로 Car 생성 성공")
    void create_with_valid_name() {
        Car a = new Car("hsuu");
        Car b = new Car("suu");
        assertThat(a.getName()).isEqualTo("hsuu");
        assertThat(b.getName()).isEqualTo("suu");
        assertThat(a.getPosition()).isZero();
    }

    @Test
    @DisplayName("이름이 비거나 공백만인 경우 예외 발생")
    void create_with_blank_name_throws() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Car("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 5자를 초과하면 예외 발생")
    void create_with_too_long_name_throws() {
        assertThatThrownBy(() -> new Car("hsmygit")) // 7글자
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("moveForward 호출 시 위치가 1 증가")
    void move_forward_increments_position() {
        Car car = new Car("pobi");
        car.moveForward();
        assertThat(car.getPosition()).isEqualTo(1);
    }
}
