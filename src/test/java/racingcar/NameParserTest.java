package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class NameParserTest {

    @Test
    @DisplayName("쉼표 기준으로 이름들을 파싱하고 trim 처리한다")
    void parse_ok_basicAndTrim() {
        List<String> names = NameParser.parseNames("  pobi ,  woni,jun ");
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Nested
    class Validation {
        @Test
        @DisplayName("빈 입력은 오류")
        void empty_input() {
            assertThatThrownBy(() -> NameParser.parseNames(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("[ERROR]");
        }

        @Test
        @DisplayName("이름이 비었거나 공백만인 경우 오류")
        void blank_name() {
            assertThatThrownBy(() -> NameParser.parseNames("pobi,,jun"))
                    .isInstanceOf(IllegalArgumentException.class);

            assertThatThrownBy(() -> NameParser.parseNames("pobi,   ,jun"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("각 이름은 5자 이하여야 한다")
        void length_over5() {
            assertThatThrownBy(() -> NameParser.parseNames("pobi,orange"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
