package racingcar.domain;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

class CarNameTest {
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "foobar"}) // 빈/공백-only/6자
    void invalid_name_throws(String input) {
        assertThatThrownBy(() -> new CarName(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void valid_name_ok() {
        CarName name = new CarName("pobi");
        // equals/hashCode는 나중에 필요 시 추가
        assertThat(name.value()).isEqualTo("pobi");
    }
}