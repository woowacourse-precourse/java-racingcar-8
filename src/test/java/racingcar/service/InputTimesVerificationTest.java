package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class InputTimesVerificationTest {

    @Test
    @DisplayName("올바른 숫자 입력 시 예외가 발생하지 않는다")
    void validNumber_shouldNotThrowException() {
        assertThatCode(() -> InputTimesVerification.inputTimesAllVerification("5"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("문자 입력 시 예외 발생")
    void alphabetInput_shouldThrowException() {
        assertThatThrownBy(() -> InputTimesVerification.inputTimesAllVerification("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("올바르지 않은 문자입니다");
    }

    @Test
    @DisplayName("음수 입력 시 예외 발생")
    void negativeNumber_shouldThrowException() {
        assertThatThrownBy(() -> InputTimesVerification.inputTimesAllVerification("-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("올바르지 않은 문자입니다");
    }

    @Test
    @DisplayName("0 입력 시 예외 발생")
    void zeroInput_shouldThrowException() {
        assertThatThrownBy(() -> InputTimesVerification.inputTimesAllVerification("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("횟수는 0으로 시작할 수 없습니다.");
    }

    @Test
    @DisplayName("공백 입력 시 예외 발생")
    void blankInput_shouldThrowException() {
        assertThatThrownBy(() -> InputTimesVerification.inputTimesAllVerification(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("올바르지 않은 문자입니다");
    }

    @Test
    @DisplayName("입력하지 않았을 때 예외 발생")
    void emptyInput_shouldThrowException() {
        assertThatThrownBy(() -> InputTimesVerification.inputTimesAllVerification(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("횟수를 입력하지 않았습니다");
    }
}
