package racingcar.common;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidationTest {
    @Test
    @DisplayName("올바른 자동차 입력 시 리스트로 반환된다")
    void inputCorrectCar() {
        // given
        String input = "pobi,woni,jun,hyung";

        // when
        List<String> cars = InputValidation.carValid(input);

        // then
        assertThat(cars).isEqualTo(List.of("pobi", "woni", "jun", "hyung"));
    }

    @Test
    @DisplayName("자동차 이름이 비어있으면 예외가 발생한다")
    void inputEmptyCar() {
        // given
        String input = "";

        // then
        assertThatThrownBy(() -> InputValidation.carValid(input)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorCode.EMPTY_CAR_INPUT.getErrorMessage());
    }

    @Test
    @DisplayName(", 사이에 자동차 이름이 비어있으면 예외가 발생한다")
    void inputBetweenCommaEmptyCar() {
        // given
        String input = "pobi,,jun";

        // then
        assertThatThrownBy(() -> InputValidation.carValid(input)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorCode.WRONG_CAR_INPUT.getErrorMessage());
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과 예외가 발생한다")
    void inputOverNameCar() {
        // given
        String input = "pobijn,wonij";

        // then
        assertThatThrownBy(() -> InputValidation.carValid(input)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorCode.INVALID_CAR_NAME_LENGTH.getErrorMessage());
    }

    @Test
    @DisplayName("올바른 이동 횟수를 입력 시 정수로 반환된다")
    void inputCorrectCount() {
        //given
        String input = "5";

        //when
        int car = InputValidation.tryCountValid(input);

        //then
        assertThat(car).isEqualTo(5);
    }

    @Test
    @DisplayName("이동 횟수를 음수로 입력하면 예외가 발생한다")
    void inputMinusCount() {
        // given
        String input = "-1";

        // then
        assertThatThrownBy(() -> InputValidation.tryCountValid(input)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorCode.EMPTY_COUNT_INPUT.getErrorMessage());
    }

    @Test
    @DisplayName("이동 횟수를 0으로 입력하면 예외가 발생한다")
    void inputZeroCount() {
        // given
        String input = "0";

        // then
        assertThatThrownBy(() -> InputValidation.tryCountValid(input)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorCode.EMPTY_COUNT_INPUT.getErrorMessage());
    }

    @Test
    @DisplayName("이동 횟수를 소수로 입력하면 예외가 발생한다")
    void inputDecimalCount() {
        // given
        String input = "15.7";

        // then
        assertThatThrownBy(() -> InputValidation.tryCountValid(input)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ErrorCode.WRONG_COUNT_INPUT.getErrorMessage());
    }
}