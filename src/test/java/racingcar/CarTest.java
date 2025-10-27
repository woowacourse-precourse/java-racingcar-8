package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.util.Validators;
import static org.assertj.core.api.Assertions.*;

class CarTest {

    @Test
    @DisplayName("자동차 이름 규칙과 forward 동작을 검증한다")
    void car_name_and_forward() {
        Car car = new Car("pobi");
        assertThat(car.getPosition()).isZero();

        car.forward();
        assertThat(car.getPosition()).isEqualTo(1);

        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Car("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수 입력은 1 이상 정수만 허용된다")
    void validate_attempt_input() {
        assertThat(Validators.parsePositiveInt("3")).isEqualTo(3);
        assertThatThrownBy(() -> Validators.parsePositiveInt("0"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Validators.parsePositiveInt("-1"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Validators.parsePositiveInt("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
