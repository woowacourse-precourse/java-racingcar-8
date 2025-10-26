package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.support.Validators;
import racingcar.support.error.ErrorCode;

import static org.assertj.core.api.Assertions.*;

@DisplayName("시도 횟수 검증(Validators.validateAttempts)")
public class ValidatorsAttemptsTest {

    @Test
    @DisplayName("정상 정수/공백 포함 정수는 통과")
    void parsesValidPositiveIntegers() {
        assertThat(Validators.validateAttempts("5")).isEqualTo(5);
        assertThat(Validators.validateAttempts(" 7 ")).isEqualTo(7);
    }

    @Test
    @DisplayName("비정수 입력은 예외")
    void throwsOnNonNumeric() {
        assertThatThrownBy(() -> Validators.validateAttempts("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_ATTEMPTS_FORMAT.message());
        assertThatThrownBy(() -> Validators.validateAttempts(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.EMPTY_INPUT.message());
    }

    @Test
    @DisplayName("0 또는 음수면 예외")
    void throwsOnZeroOrNegative() {
        assertThatThrownBy(() -> Validators.validateAttempts("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_ATTEMPTS_RANGE.message());
        assertThatThrownBy(() -> Validators.validateAttempts("-1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_ATTEMPTS_RANGE.message());
    }

    @Test
    @DisplayName("입력이 null이면 예외")
    void throwsOnNullInput() {
        assertThatThrownBy(() -> Validators.validateAttempts(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.NULL_INPUT.message());
    }

    @Test
    @DisplayName("정수 범위 초과 입력은 예외")
    void throwsOnIntegerOverflow() {
        assertThatThrownBy(() -> Validators.validateAttempts("12312312312"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.INVALID_ATTEMPTS_FORMAT.message());
    }


}
