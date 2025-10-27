package racingcar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {
    private final Validator validator = new Validator();

    @Test
    void 정상적인_자동차_이름() {
        validator.validateCarNames("pobi,woni,jun");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  "})
    void 빈_자동차_이름(String input) {
        assertThatThrownBy(() -> validator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름이_5자_초과() {
        assertThatThrownBy(() -> validator.validateCarNames("pobiii"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 정상적인_시도_횟수() {
        int result = validator.validateRoundCount("5");
        assertThat(result).isEqualTo(5);
    }

    @Test
    void 시도_횟수가_숫자가_아님() {
        assertThatThrownBy(() -> validator.validateRoundCount("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수가_0이하() {
        assertThatThrownBy(() -> validator.validateRoundCount("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}