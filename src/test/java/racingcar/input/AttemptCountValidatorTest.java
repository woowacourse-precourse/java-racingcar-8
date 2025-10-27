package racingcar.input;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.ErrorMessage;

class AttemptCountValidatorTest {

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 100})
    @DisplayName("시도 횟수가 1 이상이면 검증 성공")
    void validateValidAttemptCount(int attemptCount) {
        assertDoesNotThrow(() -> AttemptCountValidator.validate(attemptCount));
        assertDoesNotThrow(() -> AttemptCountValidator.validate(attemptCount));
        assertDoesNotThrow(() -> AttemptCountValidator.validate(attemptCount));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10, -100})
    @DisplayName("시도 횟수가 1 미만이면 예외 발생")
    void validateInvalidAttemptCount(int attemptCount) {
        assertThatThrownBy(() -> AttemptCountValidator.validate(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_ATTEMPT_COUNT.getMessage());
    }

}
