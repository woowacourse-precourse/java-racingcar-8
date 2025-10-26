package racingcar.validator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {
    private InputValidator inputValidator;

    @BeforeEach
    void setUp() {
        inputValidator = new InputValidator();
    }

    @DisplayName("유효한 자동차 이름들을 검증하면 예외가 발생하지 않는다")
    @Test
    void validateValidCarNames() {
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");

        assertThatCode(() -> inputValidator.validateCarNames(carNames))
                .doesNotThrowAnyException();
    }

    @DisplayName("자동차 이름이 5자를 초과하면 예외가 발생한다")
    @Test
    void validateCarNameLengthExceeds() {
        List<String> carNames = Arrays.asList("pobi", "javaji");

        assertThatThrownBy(() -> inputValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @DisplayName("자동차 이름이 빈 문자열이면 예외가 발생한다")
    @Test
    void validateCarNameEmpty() {
        List<String> carNames = Arrays.asList("pobi", "");

        assertThatThrownBy(() -> inputValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 문자열");
    }

    @DisplayName("자동차 이름 목록이 비어있으면 예외가 발생한다")
    @Test
    void validateCarNamesListEmpty() {
        List<String> carNames = Collections.emptyList();

        assertThatThrownBy(() -> inputValidator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("최소 1개 이상");
    }

    @DisplayName("유효한 시도 횟수를 검증하면 예외가 발생하지 않는다")
    @ParameterizedTest
    @ValueSource(ints = {1, 5, 10, 100})
    void validateValidAttemptCount(int attemptCount) {
        assertThatCode(() -> inputValidator.validateAttemptCount(attemptCount))
                .doesNotThrowAnyException();
    }

    @DisplayName("시도 횟수가 0 이하이면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10})
    void validateAttemptCountZeroOrNegative(int attemptCount) {
        assertThatThrownBy(() -> inputValidator.validateAttemptCount(attemptCount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }
}

