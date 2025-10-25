package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class RoundTest {

    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "10", "50"})
    void 이동_시도_횟수_입력받기(String inputText) {
        assertThatCode(() -> Round.from(inputText))
                .doesNotThrowAnyException();
    }

    @Test
    void 입력_값이_null이면_예외_발생() {
        assertThatThrownBy(() -> Round.from(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "\t", " ", "  ", "\n", "\r", "\f"})
    void 입력_값이_비어있으면_에러_발생(String inputText) {
        assertThatThrownBy(() -> Round.from(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "bsdf", "{[."})
    void 입력_값이_숫자가_아닌_문자열이라면_에러_발생(String inputText) {
        assertThatThrownBy(() -> Round.from(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력_값이_음수라면_예외_발생() {
        String inputText = "-1";

        assertThatThrownBy(() -> Round.from(inputText))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
