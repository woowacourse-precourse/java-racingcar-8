package racingcar.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NameTest {

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   "})
    void 이름이_공백이면_예외(String raw) {
        assertThatThrownBy(() -> Name.of(raw))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 다섯자_초과면_예외() {
        assertThatThrownBy(() -> Name.of("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", "abcde"})
    void 경계값_정상(String raw) {
        assertThat(Name.of(raw).value()).isEqualTo(raw);
    }
}
