package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.controller.InputValidator;

public class ValidatorTest {

    @Test
    void 시도할_횟수가_0_이하일_경우() {
        assertThatThrownBy(() ->
                InputValidator.validateRoundCount("-1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도할_횟수가_숫자가_아닐_경우() {
        assertThatThrownBy(() ->
                InputValidator.validateRoundCount("a"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도할_횟수가_정상_숫자일_경우() {
        String roundCount = "2";
        assertThat(InputValidator.validateRoundCount(roundCount)).isEqualTo(2);
    }
}
