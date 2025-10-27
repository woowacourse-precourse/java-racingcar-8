package racingcar.support;

import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NameParserTest {

    @Test
    @DisplayName("쉼표 CSV 입력을 공백 제거 후 리스트로 반환한다")
    void parseCsv_trim() {
        List<String> names = NameParser.parseCsv(" pobi,  jun , woni ");
        assertThat(names).containsExactly("pobi", "jun", "woni");
    }

    @Test
    @DisplayName("빈 문자열만 있는 경우 예외")
    void parseCsv_empty() {
        assertThatThrownBy(() -> NameParser.parseCsv(" , , "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null 입력은 예외")
    void parseCsv_null() {
        assertThatThrownBy(() -> NameParser.parseCsv(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
