package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NameParserTest {
    @Test
    @DisplayName("쉼표로 분리 후 trim 및 빈 요소 제거")
    void parseCommaSeparated_basic() {
        List<String> names = NameParser.parseCommaSeparated(" pobi, , jun ,woni ,,");
        assertThat(names).containsExactly("pobi", "jun", "woni");
    }

    @Test
    @DisplayName("모든 요소가 빈 값이면 예외")
    void parseCommaSeparated_all_blank_is_error() {
        assertThatThrownBy(() -> NameParser.parseCommaSeparated(" , ,  ,"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("앞뒤에 구분자가 있어도 정상적으로 이름을 파싱한다")
    void parseCommaSeparated_with_leading_and_trailing_comma() {
        List<String> names = NameParser.parseCommaSeparated(",pobi,,jun,");
        assertThat(names).containsExactly("pobi", "jun");
    }
}
