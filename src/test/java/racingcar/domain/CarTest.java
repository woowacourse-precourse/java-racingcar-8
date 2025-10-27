package racingcar.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class CarTest {

    private Car car;

    @BeforeEach
    void setUp() {
        car = new Car("pobi");
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("자동차는 무작위 값이 4 이상일 때 전진한다")
    void move_forward(int power) {
        car.move(power);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("자동차는 무작위 값이 3 이하일 때 멈춘다")
    void stop(int power) {
        car.move(power);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("isAt 메소드는 현재 위치와 일치하는지 확인한다")
    void isAt() {
        car.move(4);
        assertThat(car.isAt(1)).isTrue();
        assertThat(car.isAt(0)).isFalse();
    }

    @Test
    @DisplayName("findMaxPosition은 더 큰 값을 반환한다")
    void findMaxPosition() {
        car.move(4);

        int maxPosition = car.findMaxPosition(0);
        assertThat(maxPosition).isEqualTo(1);

        int samePosition = car.findMaxPosition(1);
        assertThat(samePosition).isEqualTo(1);

        int greaterPosition = car.findMaxPosition(2);
        assertThat(greaterPosition).isEqualTo(2);
    }
}
