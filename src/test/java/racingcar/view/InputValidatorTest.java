package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.support.InputValidator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {
    private static final String MESSAGE = "시도 횟수는 1 이상의 정수여야 합니다.";

    @ParameterizedTest
    @ValueSource(strings = {"1", "3", "5", "7"})
    @DisplayName("양의 정수 문자열은 그대로 숫자로 파싱된다")
    void returnsInt_whenValid(String validRaw) {
        // when
        int result = InputValidator.parsePositiveIntOrThrow(validRaw, MESSAGE);

        // then
        assertThat(result)
                .as("'%s' 는 int %s 로 변환돼야 한다", validRaw, validRaw)
                .isEqualTo(Integer.parseInt(validRaw));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "00", "000"})
    @DisplayName("0 또는 0만 있는 문자열은 예외를 던진다")
    void throws_whenZero(String zeroRaw) {
        assertThatThrownBy(() ->
                InputValidator.parsePositiveIntOrThrow(zeroRaw, MESSAGE)
        )
                .as("'%s' 는 1 이상이 아니므로 예외가 발생해야 한다", zeroRaw)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "-3", "-42"})
    @DisplayName("음수 문자열은 예외를 던진다")
    void throws_whenNegative(String negativeRaw) {
        assertThatThrownBy(() ->
                InputValidator.parsePositiveIntOrThrow(negativeRaw, MESSAGE)
        )
                .as("'%s' 는 음수이므로 허용되지 않는다", negativeRaw)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "12a", "one", "1 2", "3.14"})
    @DisplayName("정수가 아닌 문자열은 예외를 던진다")
    void throws_whenNotNumber(String invalidRaw) {
        assertThatThrownBy(() ->
                InputValidator.parsePositiveIntOrThrow(invalidRaw, MESSAGE)
        )
                .as("'%s' 는 정수가 아니므로 예외가 발생해야 한다", invalidRaw)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   ", "\t", "\n"})
    @DisplayName("빈 문자열 또는 공백만 있는 문자열은 예외를 던진다")
    void throws_whenBlank(String blankRaw) {
        assertThatThrownBy(() ->
                InputValidator.parsePositiveIntOrThrow(blankRaw, MESSAGE)
        )
                .as("공백/빈 문자열은 허용되지 않는다: '%s'", blankRaw)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(MESSAGE);
    }
}
