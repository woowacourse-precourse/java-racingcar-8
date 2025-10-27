package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Car 단위 테스트")
class CarTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "abcdef"})
    @DisplayName("잘못된 이름 입력 시 예외 발생")
    void 잘못된_이름_입력_시_예외_발생(String invalidName) {
        assertThatThrownBy(() -> new Car(invalidName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름");
    }

    @Test
    @DisplayName("랜덤값이 기준 이상이면 position 증가")
    void 랜덤값_기준이상_이면_position_증가() {
        Car car = new Car("pobi");
        assertThat(car.getPosition()).isZero();

        car.move(4);
        assertThat(car.getPosition()).isEqualTo(1);

        car.move(9);
        assertThat(car.getPosition()).isEqualTo(2);
    }

    @Test
    @DisplayName("랜덤값이 기준 미만이면 position 미변경")
    void 랜덤값_기준미만_이면_position_미변경() {
        Car car = new Car("woni");
        car.move(0);
        car.move(3);
        assertThat(car.getPosition()).isZero();
    }
}
