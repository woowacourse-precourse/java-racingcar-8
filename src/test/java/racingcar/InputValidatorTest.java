package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.validator.InputValidator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    private final InputValidator inputValidator = new InputValidator();

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다")
    void validateCarNameLength() {
        // given
        String[] names = {"pobi", "toolongname"};

        // when & then
        assertThatThrownBy(() -> inputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("자동차 이름이 빈 문자열이면 예외가 발생한다")
    void validateCarNameEmpty() {
        // given
        String[] names = {"pobi", ""};

        // when & then
        assertThatThrownBy(() -> inputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복된 자동차 이름이 있으면 예외가 발생한다")
    void validateCarNameDuplicates() {
        // given
        String[] names = {"pobi", "woni", "pobi"};

        // when & then
        assertThatThrownBy(() -> inputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시도 횟수를 정수로 변환한다")
    void validateAndParseRoundCount() {
        // given
        String input = "5";

        // when
        int result = inputValidator.validateAndParseRoundCount(input);

        // then
        assertThat(result).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", "", " ", "12a"})
    @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생한다")
    void validateRoundCountWithInvalidFormat(String input) {
        // when & then
        assertThatThrownBy(() -> inputValidator.validateAndParseRoundCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100"})
    @DisplayName("시도 횟수가 1보다 작으면 예외가 발생한다")
    void validateRoundCountWithNonPositive(String input) {
        // when & then
        assertThatThrownBy(() -> inputValidator.validateAndParseRoundCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }
}