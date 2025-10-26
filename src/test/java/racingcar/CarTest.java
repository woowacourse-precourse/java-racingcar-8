package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

public class CarTest {
    @DisplayName("자동차는 무작위 숫자가 4 이상일 경우 전진한다.")
    @ParameterizedTest
    @ValueSource(ints = {4, 5, 9})
    void move(int randomNumber) {
        // given (주어진 상황)
        Car car = new Car("pobi");
        int initialPosition = car.getPosition();

        // when (이 행동을 했을 때)
        car.move(randomNumber);

        // then (이런 결과가 나와야 한다)
        assertThat(car.getPosition()).isEqualTo(initialPosition + 1);
    }

    @DisplayName("자동차는 무작위 숫자가 3 이하일 경우 멈춘다.")
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 3})
    void stop(int randomNumber) {
        // given
        Car car = new Car("pobi");
        int initialPosition = car.getPosition();

        // when
        car.move(randomNumber);

        // then
        assertThat(car.getPosition()).isEqualTo(initialPosition);
    }

    @Test
    @DisplayName("자동차 이름을 올바르게 반환한다")
    void getName() {
        // given
        String carName = "pobi";
        Car car = new Car(carName);

        // when
        String name = car.getName();

        // then
        assertThat(name).isEqualTo(carName);
    }
}

