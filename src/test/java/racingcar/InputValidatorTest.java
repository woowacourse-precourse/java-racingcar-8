package test.java.racingcar;

import main.java.racingcar.InputValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    @Test
    @DisplayName("정상적인 자동차 이름 입력")
    void validateCarNames_Success() {
        String input = "pobi,woni,jun";
        String[] result = InputValidator.validateAndParseCarNames(input);
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void validateCarNames_ExceedMaxLength() {
        String input = "pobi,woniiii,jun";
        assertThatThrownBy(() -> InputValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    @DisplayName("빈 자동차 이름이 있으면 예외 발생")
    void validateCarNames_EmptyName() {
        String input = "pobi,,jun";
        assertThatThrownBy(() -> InputValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 값");
    }

    @Test
    @DisplayName("중복된 자동차 이름이 있으면 예외 발생")
    void validateCarNames_DuplicateName() {
        String input = "pobi,woni,pobi";
        assertThatThrownBy(() -> InputValidator.validateAndParseCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("null 입력 시 예외 발생")
    void validateCarNames_Null() {
        assertThatThrownBy(() -> InputValidator.validateAndParseCarNames(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("정상적인 시도 횟수 입력")
    void validateTrialCount_Success() {
        String input = "5";
        int result = InputValidator.validateAndParseTrialCount(input);
        assertThat(result).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-5"})
    @DisplayName("0 이하의 시도 횟수 입력 시 예외 발생")
    void validateTrialCount_ZeroOrNegative(String input) {
        assertThatThrownBy(() -> InputValidator.validateAndParseTrialCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", ""})
    @DisplayName("숫자가 아닌 시도 횟수 입력 시 예외 발생")
    void validateTrialCount_NotNumber(String input) {
        assertThatThrownBy(() -> InputValidator.validateAndParseTrialCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }
}
