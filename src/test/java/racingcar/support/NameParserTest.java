package racingcar.support;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class NameParserTest {

    @Test
    @DisplayName("쉼표로 구분된 이름을 트리밍하여 리스트로 반환한다")
    void parseNames_ok() {
        List<String> names = NameParser.parseNames(" pobi , woni , jun ");
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("빈 값(, 사이에 아무것도 없음)이 있으면 예외")
    void parseNames_emptyToken() {
        assertThatThrownBy(() -> NameParser.parseNames("pobi,,jun"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("길이 1~5를 벗어나면 예외")
    void parseNames_lengthViolation() {
        assertThatThrownBy(() -> NameParser.parseNames("pobibibi")) // 8자
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null 입력이면 예외")
    void parseNames_null() {
        assertThatThrownBy(() -> NameParser.parseNames(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복 이름이 있으면 예외")
    void parseNames_duplicate() {
        assertThatThrownBy(() -> NameParser.parseNames("pobi,woni,pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
