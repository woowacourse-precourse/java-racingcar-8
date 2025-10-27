package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {

    @Test
    @DisplayName("자동차 생성 시 이름과 초기 위치가 0으로 설정된다")
    void createCar() {
        Car car = new Car("pobi");

        assertThat(car.getName()).isEqualTo("pobi");
        assertThat(car.getPosition()).isEqualTo(0);
    }

    @ParameterizedTest  // ⭐ Parameterized Test 활용!
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("랜덤 값이 4 이상이면 전진한다")
    void moveWhenRandomValueIsGreaterThanOrEqualTo4(int randomValue) {
        Car car = new Car("pobi");

        car.move(randomValue);

        assertThat(car.getPosition()).isEqualTo(1);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("랜덤 값이 3 이하면 멈춘다")
    void stopWhenRandomValueIsLessThan4(int randomValue) {
        Car car = new Car("pobi");

        car.move(randomValue);

        assertThat(car.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다")
    void validateNameLength() {
        assertThatThrownBy(() -> new Car("pobi123"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    @DisplayName("자동차 이름이 비어있으면 예외가 발생한다")
    void validateNameEmpty() {
        assertThatThrownBy(() -> new Car(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    @DisplayName("자동차 이름이 null이면 예외가 발생한다")
    void validateNameNull() {
        assertThatThrownBy(() -> new Car(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("현재 위치가 최대 위치와 같으면 우승자이다")
    void isWinner() {
        Car car = new Car("pobi");
        car.move(5);
        car.move(5);

        assertThat(car.isWinner(2)).isTrue();
    }

    @Test
    @DisplayName("현재 위치가 최대 위치보다 작으면 우승자가 아니다")
    void isNotWinner() {
        Car car = new Car("pobi");
        car.move(5);

        assertThat(car.isWinner(2)).isFalse();
    }
}