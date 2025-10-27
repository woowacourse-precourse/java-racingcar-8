package racingcar;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

public class CarTest {

    @Test
    @DisplayName("자동차의 이름은 5글자 이하이어야 한다")
    void car_name_test() {
        Assertions.assertThatThrownBy(() -> new Car("aaaaaa"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("자동차의 이름은 null이거나 공백일 수 없다")
    void car_name_is_not_null_not_empty(String name) {
        Assertions.assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차의 위치는 0이상이어야 한다")
    void car_position_non_negative() {
        Assertions.assertThatThrownBy(() -> new Car("test", -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차가 전진 조건을 만족하면 전진한다")
    void car_go() {
        Car goCar = new Car("test", 1);

        goCar.move(() -> true);

        Assertions.assertThat(goCar.getPosition()).isEqualTo(2);
    }

    @Test
    @DisplayName("자동차가 전진 조건을 불만족하면 멈춘다")
    void car_stop() {
        Car stopCar = new Car("test", 1);

        stopCar.move(() -> false);

        Assertions.assertThat(stopCar.getPosition()).isEqualTo(1);
    }
}
