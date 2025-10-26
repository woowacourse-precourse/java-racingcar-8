package racingcar.domain.race;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import racingcar.domain.race.AttemptCount;
import racingcar.exception.ErrorMessage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AttemptCountTest {

    @DisplayName("유효한 시도 횟수로 AttemptCount를 생성한다")
    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "5", "10", "100", "2147483647"})
    void should_CreateAttemptCount_When_ValueIsValid(String input) {
        // when
        AttemptCount attemptCount = AttemptCount.create(input);

        // then
        assertThat(attemptCount.getValue()).isEqualTo(Integer.parseInt(input));
    }

    @DisplayName("정수가 아닌 입력으로 생성 시 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", " ", "", ","})
    void should_ThrowException_When_InputIsNotInteger(String input) {
        // when & then
        assertThatThrownBy(() -> AttemptCount.create(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_ATTEMPT_COUNT_FORMAT.toString());
    }

    @DisplayName("Integer 범위를 초과하는 입력으로 생성 시 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"2147483648", "9999999999", "999999999999999999"})
    void should_ThrowException_When_InputExceedsIntegerRange(String input) {
        // when & then
        assertThatThrownBy(() -> AttemptCount.create(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_ATTEMPT_COUNT_FORMAT.toString());
    }

    @DisplayName("음수 입력 시 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"-1", "-5", "-100", "-2147483648"})
    void should_ThrowException_When_InputIsNegative(String input) {
        // when & then
        assertThatThrownBy(() -> AttemptCount.create(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_ATTEMPT_COUNT_RANGE.toString());
    }
}

