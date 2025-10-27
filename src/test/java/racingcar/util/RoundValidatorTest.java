package racingcar.util;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class RoundValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"1", "100", "2147483647"})
    void 라운드수_정상_체크(String round) {
        // when  // then
        RoundValidator.validate(round);
    }

    @ParameterizedTest
    @NullSource
    void 라운드수_널_체크(String round) {
        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RoundValidator.validate(round))
                .withMessage("시도할 횟수는 1 이상의 정수여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  ", "\t", "\n"})
    void 라운드수_공백_체크(String round) {
        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RoundValidator.validate(round))
                .withMessage("시도할 횟수는 1 이상의 정수여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "-2147483649"})
    void 라운드수_음수_체크(String round) {
        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RoundValidator.validate(round))
                .withMessage("시도할 횟수는 1 이상의 정수여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"3.14", "1.0", "1.00"})
    void 라운드수_소수_체크(String round) {
        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RoundValidator.validate(round))
                .withMessage("시도할 횟수는 1 이상의 정수여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"2147483648", "10000000000"})
    void 라운드수_양수범위_체크(String round) {
        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> RoundValidator.validate(round))
                .withMessage("시도할 횟수는 1 이상의 정수여야 합니다.");
    }
}
