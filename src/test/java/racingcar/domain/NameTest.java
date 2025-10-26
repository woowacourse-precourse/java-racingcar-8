package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class NameTest {

    @Test
    @DisplayName("정상: 공백을 제거하고 1~5자면 생성된다")
    void create_valid_trimmed() {
        Name name = new Name("  pobi  ");
        assertEquals("pobi", name.value());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    @DisplayName("예외: 빈 문자열(트림 후 빈값)은 허용되지 않는다")
    void create_blank_shouldThrow(String input) {
        assertThrows(IllegalArgumentException.class, () -> new Name(input));
    }

    @Test
    @DisplayName("예외: null은 허용되지 않는다")
    void create_null_shouldThrow() {
        assertThrows(NullPointerException.class, () -> new Name(null));
        NullPointerException e = assertThrows(NullPointerException.class, () -> new Name(null));
        assertEquals("이름은 비어있을 수 없습니다.", e.getMessage());
    }

    @Test
    @DisplayName("예외: 6자 이상이면 허용되지 않는다")
    void create_over5_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new Name("junnnn"));
    }
}
