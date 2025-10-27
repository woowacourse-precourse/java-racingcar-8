package racingcar.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    @Test
    @DisplayName("자동차 이름이 비어있으면 예외가 발생한다")
    void validateEmptyCarNames() {
        assertThatThrownBy(() -> InputValidator.validateCarNames(""))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("빈 값");
    }

    @Test
    @DisplayName("자동차 이름이 null이면 예외가 발생한다")
    void validateNullCarNames() {
        assertThatThrownBy(() -> InputValidator.validateCarNames(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("빈 값");
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다")
    void validateCarNameLength() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobi,javaji"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("5자");
    }

    @Test
    @DisplayName("자동차 이름에 빈 문자열이 포함되면 예외가 발생한다")
    void validateCarNameWithEmptyString() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobi,,woni"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("빈 값");
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 예외가 발생한다")
    void validateDuplicateCarNames() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobi,pobi"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("정상적인 자동차 이름은 검증을 통과한다")
    void validateValidCarNames() {
        InputValidator.validateCarNames("pobi,woni,jun");
    }

    @Test
    @DisplayName("자동차 이름을 파싱하여 리스트로 반환한다")
    void parseCarNames() {
        List<String> names = InputValidator.parseToCarNames("pobi,woni,jun");

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름 파싱 시 공백을 제거한다")
    void parseCarNamesWithSpaces() {
        List<String> names = InputValidator.parseToCarNames("pobi, woni , jun");

        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("시도 횟수가 비어있으면 예외가 발생한다")
    void validateEmptyRounds() {
        assertThatThrownBy(() -> InputValidator.validateRounds(""))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("빈 값");
    }

    @Test
    @DisplayName("시도 횟수가 null이면 예외가 발생한다")
    void validateNullRounds() {
        assertThatThrownBy(() -> InputValidator.validateRounds(null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("빈 값");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", "일", "1a"})
    @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생한다")
    void validateNonNumericRounds(String input) {
        assertThatThrownBy(() -> InputValidator.validateRounds(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("숫자");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-10"})
    @DisplayName("시도 횟수가 1 미만이면 예외가 발생한다")
    void validateNegativeRounds(String input) {
        assertThatThrownBy(() -> InputValidator.validateRounds(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("1 이상");
    }

    @Test
    @DisplayName("정상적인 시도 횟수는 검증을 통과한다")
    void validateValidRounds() {
        InputValidator.validateRounds("5");
    }

    @Test
    @DisplayName("시도 횟수를 파싱하여 정수로 반환한다")
    void parseRounds() {
        int rounds = InputValidator.parseToRounds("5");

        assertThat(rounds).isEqualTo(5);
    }

    @Test
    @DisplayName("시도 횟수 파싱 시 공백을 제거한다")
    void parseRoundsWithSpaces() {
        int rounds = InputValidator.parseToRounds("  5  ");

        assertThat(rounds).isEqualTo(5);
    }
}