package racingcar.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarDriverNameValidatorTest {

    @Test
    @DisplayName("모든 이름이 유효한 경우(1~5자) 예외가 발생하지 않는다.")
    void validateCarNames_success() {
        // when & then
        assertThatCode(() -> CarDriverNameValidator.validateCarNames("pobi,woni,jun"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("이름 중 5자를 초과하는 이름이 있으면 IllegalArgumentException을 던진다.")
    void validateCarNames_exceed_max_length() {
        // when & then
        assertThatThrownBy(() -> CarDriverNameValidator.validateCarNames("pobi,woni,javaji"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하만 가능합니다.");
    }

    @ParameterizedTest
    @DisplayName("이름이 공백이거나 비어있으면 IllegalArgumentException을 던진다.")
    @ValueSource(strings = {"pobi,,jun", " ", " ,pobi"})
    void validateCarNames_blank_or_empty(String input) {
        // when & then
        assertThatThrownBy(() -> CarDriverNameValidator.validateCarNames(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1자 이상");
    }

    @Test
    @DisplayName("입력이 빈 문자열이면 IllegalArgumentException을 던진다.")
    void validateCarNames_empty_input() {
        // when & then
        assertThatThrownBy(() -> CarDriverNameValidator.validateCarNames(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름이 입력되지 않았습니다.");
    }

    @Test
    @DisplayName("입력이 null이면 IllegalArgumentException을 던진다.")
    void validateCarNames_null_input() {
        // when & then
        assertThatThrownBy(() -> CarDriverNameValidator.validateCarNames(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름이 입력되지 않았습니다.");
    }

    @Test
    @DisplayName("입력이 쉼표(,) 하나이면 예외를 던진다.")
    void validateCarNames_only_delimiter() {
        // when & then
        assertThatThrownBy(() -> CarDriverNameValidator.validateCarNames(","))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름 앞뒤에 공백이 있어도 5자를 넘지 않으면 유효성 검사를 통과한다.")
    void validateCarNames_with_spaces() {
        // " pobi "의 길이는 6이므로 실패해야 합니다.
        assertThatThrownBy(() -> CarDriverNameValidator.validateCarNames(" pobi "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");

        // " p "의 길이는 3이므로 통과해야 합니다.
        assertThatCode(() -> CarDriverNameValidator.validateCarNames(" p , woni"))
                .doesNotThrowAnyException();
    }
}