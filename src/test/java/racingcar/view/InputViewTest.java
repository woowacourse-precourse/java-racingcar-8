package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputViewTest {

    InputView inputView = new InputView();

    @DisplayName("입력값이 null이거나 비어있는 경우 예외가 발생한다.")
    @Test
    void shouldThrowException_whenInputIsNullOrEmpty() {
        // given & when & then
        assertThatThrownBy(() -> inputView.checkInputIsNullOrEmpty(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("null이거나 비어있습니다.");

        assertThatThrownBy(() -> inputView.checkInputIsNullOrEmpty(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("null이거나 비어있습니다.");

        assertThatThrownBy(() -> inputView.checkInputIsNullOrEmpty("    "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("null이거나 비어있습니다.");
    }

    @DisplayName("유효한 입력값이 입력되면 예외가 발생하지 않는다.")
    @Test
    void shouldNotThrowException_whenInputIsValid() {
        // given
        String input = "valid input";

        // when & then
        inputView.checkInputIsNullOrEmpty(input);
    }

    @DisplayName("쉼표로 구분된 자동차 이름을 리스트로 반환한다.")
    @Test
    void shouldReturnTrimmedList_whenInputHasCommaSeparatedNames() {
        // given
        String input = "pobi, woni ,jun";
        List<String> expected = List.of("pobi", "woni", "jun");

        // when
        List<String> actual = inputView.parseCarNames(input);

        // then
        assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("연속된 쉼표가 있을 경우 빈 문자열을 포함하는 리스트가 반환된다.")
    @Test
    void shouldReturnListWithEmptyStrings_whenInputHasConsecutiveCommas() {
        // given
        String input = "pobi,,jun";
        List<String> expected = List.of("pobi", "", "jun");

        // when
        List<String> actual = inputView.parseCarNames(input);

        // then
        assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("빈 문자열(콤마만 있는 입력)일 경우 빈 문자열 리스트가 반환된다")
    @Test
    void shouldReturnListOfEmptyStrings_whenInputHasOnlyCommas() {
        // given
        String input = ",,,";
        List<String> expected = List.of("", "", "", "");

        // when
        List<String> actual = inputView.parseCarNames(input);

        // then
        assertThat(actual).isEqualTo(expected);
    }

    @DisplayName("입력값이 정수로 변환된다")
    @Test
    void shouldReturnInteger_whenInputIsDigit() {
        // given
        String input = "1";
        int parsedInput = Integer.parseInt(input);

        // when
        int result = inputView.parseToInteger(input);

        // then
        assertThat(result).isEqualTo(parsedInput);
    }

    @DisplayName("입력값이 정수가 아닌 경우 예외가 발생한다.")
    @Test
    void shouldThrowException_whenInputIsInvalid() {
        // given & when & then
        assertThatThrownBy(() -> inputView.parseToInteger("2.5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력값은 정수여야 합니다");

        assertThatThrownBy(() -> inputView.parseToInteger("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력값은 정수여야 합니다");

        assertThatThrownBy(() -> inputView.parseToInteger("2147483648"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력값은 정수여야 합니다");
    }

}
