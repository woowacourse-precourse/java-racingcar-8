package racingcar.application;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {

    @Test
    @DisplayName("정상적인 자동차 이름 검증")
    void validateCarNames() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        
        assertThatCode(() -> InputValidator.validateCarNames(carNames))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("빈 자동차 이름 목록 검증 시 예외")
    void validateEmptyCarNames() {
        assertThatThrownBy(() -> InputValidator.validateCarNames(Arrays.asList()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("null 자동차 이름 목록 검증 시 예외")
    void validateNullCarNames() {
        assertThatThrownBy(() -> InputValidator.validateCarNames(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름을 입력해주세요.");
    }

    @Test
    @DisplayName("빈 자동차 이름 검증 시 예외")
    void validateEmptyCarName() {
        List<String> carNames = Arrays.asList("pobi", "", "jun");
        
        assertThatThrownBy(() -> InputValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("공백 자동차 이름 검증 시 예외")
    void validateBlankCarName() {
        List<String> carNames = Arrays.asList("pobi", "   ", "jun");
        
        assertThatThrownBy(() -> InputValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    @DisplayName("6글자 자동차 이름 검증 시 예외")
    void validateLongCarName() {
        List<String> carNames = Arrays.asList("pobi", "abcdef", "jun");
        
        assertThatThrownBy(() -> InputValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");
    }

    @Test
    @DisplayName("정상적인 시도 횟수 검증")
    void validateAttemptCount() {
        assertThatCode(() -> InputValidator.validateAttemptCount("5"))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-10"})
    @DisplayName("음수 또는 0 시도 횟수 검증 시 예외")
    void validateInvalidAttemptCount(String input) {
        assertThatThrownBy(() -> InputValidator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 양수여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1.5", "1a", ""})
    @DisplayName("숫자가 아닌 시도 횟수 검증 시 예외")
    void validateNonNumericAttemptCount(String input) {
        assertThatThrownBy(() -> InputValidator.validateAttemptCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("시도 횟수 파싱")
    void parseAttemptCount() {
        assertThat(InputValidator.parseAttemptCount("5")).isEqualTo(5);
        assertThat(InputValidator.parseAttemptCount("10")).isEqualTo(10);
    }
}
