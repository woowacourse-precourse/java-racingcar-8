package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.global.exception.UserInputException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CarTest {

    @Test
    @DisplayName("자동차의 이름이 5자를 초과하면 예외가 발생한다.")
    void carNameLengthValidation() {
        // given
        String longName = "pobbii";

        // when, then
        assertThrows(UserInputException.class, () -> new Car(longName));
    }

    @Test
    @DisplayName("자동차의 이름이 공백 문자이면 예외가 발생한다.")
    void blankCarNameValidation() {
        // given
        String emptyName = "";
        String blankName = " ";

        // when, then
        assertThrows(UserInputException.class, () -> new Car(emptyName));
        assertThrows(UserInputException.class, () -> new Car(blankName));
    }

    @Test
    @DisplayName("자동차는 전진 시, 주행거리가 1 증가한다.")
    void moveForward() {
        // given
        Car car = new Car("pobi"); // 초기 주행거리 0

        // when
        int mileage = car.moveForward();

        // then
        assertThat(mileage).isEqualTo(1);
    }

}
