package racingcar.model.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.Splitter;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SplitterTest {
    @Test
    @DisplayName("`,`로 구분된 문자열을 분리한다.")
    void splitStringUsingCommaTest() {
        // given
        String value = "a,b,c";
        List<String> expectedValue = List.of("a", "b", "c");

        assertEqualsSplitString(value, expectedValue);
    }

    @Test
    @DisplayName("`,`로 구분된 문자열중에 빈문자열이 있다면 제외하고 분리한다")
    void splitStringContainingEmptyTest() {
        // given
        String value = "a,b,,c";
        List<String> expectedValue = List.of("a", "b", "c");
        // when
        assertEqualsSplitString(value, expectedValue);
    }

    @Test
    @DisplayName("`,`로 구분된 문자열중에 공백이 있다면 공백을 제거하고 분리하다")
    void splitStringContainingSpaceTest() {
        // given
        String value = "a,b, c";
        List<String> expectedValue = List.of("a", "b", "c");
        // when
        assertEqualsSplitString(value, expectedValue);
    }

    private void assertEqualsSplitString(String value, List<String> expectedValue) {
        // when
        List<String> split = Splitter.split(value);
        // then
        assertEquals(expectedValue, split);
    }
}