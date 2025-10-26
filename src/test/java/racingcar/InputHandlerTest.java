package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputHandlerTest {

    @Test
    @DisplayName("올바른 자동차 이름 입력 시 정상적으로 분리된다")
    void parseCarNames_whenValidInput() {
        String input = "pobi,woni,jun";
        String[] result = InputHandler.getCarNames(input);
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다")
    void throwException_whenNameExceedsFiveCharacters() {
        String input = "pobiiii";
        assertThatThrownBy(() -> InputHandler.getCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 0 이하일 경우 예외가 발생한다")
    void throwException_whenTryCountIsZeroOrNegative() {
        String input = "0";
        assertThatThrownBy(() -> InputHandler.getTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아닐 경우 예외가 발생한다")
    void throwException_whenTryCountIsNotNumber() {
        String input = "five";
        assertThatThrownBy(() -> InputHandler.getTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 숫자만 입력해야 합니다.");
    }

    @Test
    @DisplayName("정상적인 시도 횟수 입력 시 해당 값이 반환된다")
    void returnValue_whenValidTryCountInput() {
        int result = InputHandler.getTryCount("5");
        assertThat(result).isEqualTo(5);
    }
}
