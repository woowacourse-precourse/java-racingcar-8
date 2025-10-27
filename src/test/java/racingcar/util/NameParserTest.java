package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class NameParserTest {

    @Nested
    @DisplayName("정상 케이스")
    class ValidCases {

        @Test
        @DisplayName("쉼표 구분 + 앞/뒤 공백은 trim")
        void splitAndTrim() {
            List<String> names = NameParser.parseAndValidate("pobi, woni , jun");
            assertThat(names).containsExactly("pobi", "woni", "jun");
        }

        @Test
        @DisplayName("단일 이름 허용(쉼표 없음)")
        void singleName() {
            List<String> names = NameParser.parseAndValidate("pobi");
            assertThat(names).containsExactly("pobi");
        }

        @ParameterizedTest(name = "허용 길이(1~5): \"{0}\"")
        @ValueSource(strings = {"a", "ab", "abc", "abcd", "abcde"})
        void length1to5(String name) {
            List<String> names = NameParser.parseAndValidate(name);
            assertThat(names).containsExactly(name);
        }
    }

    @Nested
    @DisplayName("예외 케이스")
    class InvalidCases {

        @Test
        @DisplayName("null 입력")
        void nullInput() {
            assertThatThrownBy(() -> NameParser.parseAndValidate(null))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("빈 문자열 또는 공백만")
        void emptyOrWhitespace() {
            assertThatThrownBy(() -> NameParser.parseAndValidate(""))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> NameParser.parseAndValidate("   "))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("중복 쉼표로 빈 토큰 발생")
        void duplicateComma() {
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi,,jun"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("선행 쉼표")
        void leadingComma() {
            assertThatThrownBy(() -> NameParser.parseAndValidate(",pobi"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("후행 쉼표")
        void trailingComma() {
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi,"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("쉼표 없이 다른 구분자 사용 (| ; / \\ :)")
        void foreignSeparators() {
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi|woni"))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi;woni"))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi/woni"))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi\\woni"))
                    .isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi:woni"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("이름 길이 초과(6자 이상)")
        void tooLong() {
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobiii"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("쉼표 사이 공백만으로 빈 이름")
        void whitespaceOnlyToken() {
            assertThatThrownBy(() -> NameParser.parseAndValidate("pobi,   ,jun"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
