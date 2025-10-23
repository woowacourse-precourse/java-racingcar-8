package racingcar;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.validator.RoundCountValidator;

public class RoundCountValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"1", "5", "10", "100", " 5"})
    void 정상적인_라운드수_테스트(String roundCount) {
        assertThatCode(() -> RoundCountValidator.validatePositiveInteger(roundCount))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-100", "", " ", "A"})
    void 양의_정수가_아닌_경우(String input) {
        assertThatThrownBy(() -> RoundCountValidator.validatePositiveInteger(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력이 양의 정수가 아닙니다.");
    }
}
