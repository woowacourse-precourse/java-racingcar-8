package racingcar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.*;

public class CarTest {
    @Test
    @DisplayName("자동차 이름이 1~5자가 아니면 예외가 발생한다.")
    void nameLengthValidation() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Car("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("4 이상이면 자동차가 전진한다.")
    void moveForwardWhenNumberIsGreaterOrEqualFour() {
        Car car = new Car("pobi");
        car.move(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("3 이하면 자동차가 정지한다.")
    void stopWhenNumberIsLessThanFour() {
        Car car = new Car("pobi");
        car.move(3);
        assertThat(car.getPosition()).isZero();
    }
}