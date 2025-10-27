package racingcar.car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.move.MoveForward;

class CarTest {

    @DisplayName("유효한 이름으로 자동차를 생성할 수 있다.")
    @Test
    void createCar_success() {
        Car car = new Car("pobi", new MoveForward());
        assertThat(car).isNotNull();
    }

    @DisplayName("자동차 이름이 null이면 예외 발생")
    @Test
    void createCar_nullName_throwsException() {
        assertThatThrownBy(() -> new Car(null, new MoveForward()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름");
    }

    @DisplayName("자동차 이름이 공백이면 예외 발생")
    @Test
    void createCar_blankName_throwsException() {
        assertThatThrownBy(() -> new Car("  ", new MoveForward()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름");
    }

    @DisplayName("자동차 이름이 너무 길면 예외 발생")
    @Test
    void createCar_overLength_throwsException() {
        String overLengthName = "abcdef"; // CAR_MAX_LENGTH = 5 가정
        assertThatThrownBy(() -> new Car(overLengthName, new MoveForward()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("최대");
    }

    @DisplayName("자동차 이름에 공식 이름 구분자(,)외 다른 문자가 있을 시 예외 발생")
    @Test
    void createCar_invalidFormat_throwsException() {
        assertThatThrownBy(() -> new Car("car@", new MoveForward()))
                .isInstanceOf(IllegalArgumentException.class);
    }

}