package racingcar;

import org.junit.jupiter.api.Test;
import racingcar.util.InputCarNameValidator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputCarNameValidatorTest {
    @Test
    void 이름이_비어있는_경우() {
        assertThatThrownBy(() -> InputCarNameValidator.validateCarNameInput("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있");
    }

    @Test
    void 이름이_null인_경우() {
        assertThatThrownBy(() -> InputCarNameValidator.validateCarNameInput(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있");
    }

    @Test
    void 쉼표로_끝나는_경우() {
        assertThatThrownBy(() -> InputCarNameValidator.validateCarNameInput("pobi,"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("쉼표");
    }

    @Test
    void 이름이_빈문자열인_경우() {
        assertThatThrownBy(() -> InputCarNameValidator.validateCarNameToken(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있는");
    }

    @Test
    void 이름에_특수문자가_있는_경우() {
        assertThatThrownBy(() -> InputCarNameValidator.validateCarNameToken("car@"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("영문, 한글, 숫자만");
    }

    @Test
    void 이름이_5자를_초과하는_경우() {
        assertThatThrownBy(() -> InputCarNameValidator.validateCarNameToken("abcdef"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~5자");
    }

    @Test
    void 올바른_이름이_들어오는_경우() {
        assertThatCode(() -> InputCarNameValidator.validateCarNameToken("pobi"))
                .doesNotThrowAnyException();
    }
}
