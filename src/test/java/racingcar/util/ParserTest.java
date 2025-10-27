package racingcar.util;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Parser")
class ParserTest {

    @Test
    @DisplayName("자동차 이름 문자열을 쉼표(,) 기준으로 분리한다")
    void splitCarNamesByComma() {
        // given
        Parser parser = new Parser();
        String input = "pobi,woni,jun";

        // when
        List<String> names = parser.parseCarNames(input);

        // then
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("숫자 문자열을 정수로 변환한다")
    void parseCount() {
        // given
        Parser parser = new Parser();
        String input = "5";

        // when
        int count = parser.parseCount(input);

        // then
        assertThat(count).isEqualTo(5);
    }

    @Test
    @DisplayName("시도할 횟수로 숫자가 아닌 다른 문자로 입력할 경우 예외를 던진다")
    void parseCountWithInvalidInput() {
        // given
        Parser parser = new Parser();
        String input = "str";

        // when & then
        assertThatThrownBy(() -> parser.parseCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 숫자로 입력해주세요.");
    }

    @ParameterizedTest(name = "입력값이 {0}일 때 예외 발생")
    @ValueSource(strings = {"0", "-1"})
    @DisplayName("시도할 횟수가 양수가 아닌 수로 입력할 경우 예외를 던진다")
    void parseCountWithNotPositiveInput(String input) {
        // given
        Parser parser = new Parser();

        // when & then
        assertThatThrownBy(() -> parser.parseCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 양수로 입력해주세요.");
    }
}