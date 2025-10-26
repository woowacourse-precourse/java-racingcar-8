package racingcar.validation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidatorTest {

    @Test
    @DisplayName("올바른 자동차 이름들이 정상 검증된다")
    void validateCarNamesWithValidInput() {
        // given
        String input = "pobi,woni,jun";

        // when
        List<String> result = InputValidator.validateCarNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("공백이 포함된 자동차 이름들이 정상 검증된다")
    void validateCarNamesWithSpaces() {
        // given
        String input = " pobi , woni , jun ";

        // when
        List<String> result = InputValidator.validateCarNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름이 비어있을 때 예외가 발생한다")
    void validateCarNamesWithEmptyInput() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("자동차 이름이 null일 때 예외가 발생한다")
    void validateCarNamesWithNullInput() {
        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("자동차 이름이 6자 이상일 때 예외가 발생한다")
    void validateCarNamesWithLongName() {
        // given
        String input = "pobi,javaji";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @Test
    @DisplayName("올바른 시도 횟수가 정상 검증된다")
    void validateAttemptCountWithValidInput() {
        // given
        String input = "5";

        // when
        int result = InputValidator.validateAttemptCount(input);

        // then
        assertThat(result).isEqualTo(5);
    }

    @Test
    @DisplayName("공백이 포함된 시도 횟수가 정상 검증된다")
    void validateAttemptCountWithSpaces() {
        // given
        String input = " 3 ";

        // when
        int result = InputValidator.validateAttemptCount(input);

        // then
        assertThat(result).isEqualTo(3);
    }

    @Test
    @DisplayName("시도 횟수가 0일 때 예외가 발생한다")
    void validateAttemptCountWithZero() {
        // given
        String input = "0";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 음수일 때 예외가 발생한다")
    void validateAttemptCountWithNegative() {
        // given
        String input = "-1";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아닐 때 예외가 발생한다")
    void validateAttemptCountWithNonNumeric() {
        // given
        String input = "abc";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수가 비어있을 때 예외가 발생한다")
    void validateAttemptCountWithEmptyInput() {
        // given
        String input = "";

        // when & then
        assertThatThrownBy(() -> InputValidator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수를 입력해주세요.");
    }
}
