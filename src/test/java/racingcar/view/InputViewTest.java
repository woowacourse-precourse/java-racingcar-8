package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("InputView 입력 처리 테스트")
class InputViewTest {

    @ParameterizedTest
    @ValueSource(strings = {"pobi,woni,jun", "pobi , woni , jun"})
    @DisplayName("이름 문자열이 주어지면 공백을 제거하고 정제된 리스트를 반환한다.")
    void givenInputString_whenParseNames_thenReturnTrimmedList(String input) {
        // when
        List<String> result = InputView.parseNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("정상적인 이름 리스트는 예외 없이 통과해야 한다.")
    void givenValidNames_whenValidateNames_thenNoException() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");

        // when & then
        assertThatCode(() -> InputView.validateNames(names))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("이름이 비어있으면 예외가 발생해야 한다.")
    void givenEmptyName_whenValidateNames_thenThrowException() {
        // given
        List<String> names = List.of("pobi", "", "jun");

        // when & then
        assertThatThrownBy(() -> InputView.validateNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 문자열일 수 없습니다");
    }

    @Test
    @DisplayName("이름이 5자 초과면 예외가 발생한다.")
    void givenLongName_whenValidateNames_thenThrowException() {
        // given
        List<String> names = List.of("pobi", "junwoo");

        // when & then
        assertThatThrownBy(() -> InputView.validateNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    @DisplayName("이름이 중복되면 예외가 발생한다.")
    void givenDuplicateNames_whenValidateNames_thenThrowException() {
        // given
        List<String> names = List.of("pobi", "woni", "pobi");

        // when & then
        assertThatThrownBy(() -> InputView.validateNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("시도 횟수가 1 이상의 숫자면 정상적으로 파싱된다.")
    void givenValidNumber_whenParseTryCount_thenReturnInteger() {
        // given
        String input = "5";

        // when
        int result = InputView.parseTryCount(input);

        // then
        assertThat(result).isEqualTo(5);
    }

    @Test
    @DisplayName("시도 횟수가 0 이하이면 예외가 발생한다.")
    void givenZeroOrNegative_whenParseTryCount_thenThrowException() {
        // given
        String input = "0";

        // when & then
        assertThatThrownBy(() -> InputView.parseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상의 정수");
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생한다.")
    void givenNonNumber_whenParseTryCount_thenThrowException() {
        // given
        String input = "abc";

        // when & then
        assertThatThrownBy(() -> InputView.parseTryCount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력");
    }
}
