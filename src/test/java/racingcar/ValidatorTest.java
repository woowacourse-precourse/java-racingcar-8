package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.util.Validator;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void validateNameLength_ThrowsException_IfNameTooLong() {
        List<String> names = List.of("pobi", "longname");

        assertThatThrownBy(() -> Validator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    @DisplayName("자동차 이름이 공백이면 예외 발생")
    void validateNameLength_ThrowsException_IfNameIsBlank() {
        List<String> names = List.of("pobi", " ");

        assertThatThrownBy(() -> Validator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백일 수 없습니다");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", " 2"})
    @DisplayName("시도 횟수가 숫자가 아니면 예외 발생")
    void validateTryCount_ThrowsException_IfNotNumber(String input) {
        assertThatThrownBy(() -> Validator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자여야 합니다");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100"})
    @DisplayName("시도 횟수가 0 이하이면 예외 발생")
    void validateTryCount_ThrowsException_IfZeroOrNegative(String input) {
        assertThatThrownBy(() -> Validator.validateTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상의 양수");
    }
}