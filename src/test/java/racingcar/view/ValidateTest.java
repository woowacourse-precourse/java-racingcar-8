package racingcar.view;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ValidateTest {
    Validate validate = new Validate();

    @Test
    @DisplayName("입력값이 없으면 예외를 던진다.")
    void no_value() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> validate.blank(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값을 입력해주세요.");
    }

    @Test
    @DisplayName("입력값이 공백이면 예외를 던진다.")
    void is_blank() {
        // given
        String input = "      ";

        // when & then
        assertThatThrownBy(() -> validate.blank(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("값을 입력해주세요.");
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외를 던진다.")
    void long_car_name() {
        // given
        String input = "banana,apple,pineapple";

        // when & then
        assertThatThrownBy(() -> validate.carNameFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력 형식에 맞지 않습니다.");
    }

    @Test
    @DisplayName("쉼표(,)가 연속 두 번 이상 입력되면 예외를 던진다.")
    void consecutive_comma() {
        // given
        String input = "banana,apple,,grape";

        // when & then
        assertThatThrownBy(() -> validate.carNameFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력 형식에 맞지 않습니다.");
    }

    @Test
    @DisplayName("자동차 이름이 하나만 존재하면 예외를 던진다.")
    void single_car() {
        // given
        String input = "apple";

        // when & then
        assertThatThrownBy(() -> validate.carNameFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력 형식에 맞지 않습니다.");
    }

    @Test
    @DisplayName("공백이 포함되면 예외를 던진다.")
    void include_empty() {
        // given
        String input = "banana, apple";

        // when & then
        assertThatThrownBy(() -> validate.carNameFormat(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력 형식에 맞지 않습니다.");
    }

    @Test
    @DisplayName("시도 횟수가 0이면 예외를 던진다.")
    void zero() {
        // given
        String input = "0";

        // when & then
        assertThatThrownBy(() -> validate.carNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("양의 정수를 입력해주세요.");
    }

    @Test
    @DisplayName("시도 횟수가 음수이면 예외를 던진다.")
    void negative_number() {
        // given
        String input = "-1";

        // when & then
        assertThatThrownBy(() -> validate.carNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("양의 정수를 입력해주세요.");
    }

    @Test
    @DisplayName("시도 횟수 맨 앞자리가 0이면 예외를 던진다.")
    void start_with_zero() {
        // given
        String input = "01";

        // when & then
        assertThatThrownBy(() -> validate.carNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("양의 정수를 입력해주세요.");
    }

}