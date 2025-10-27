
package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputValidatorTest {

    @Test
    @DisplayName("정상적인 형식대로 자동차 이름을 입력했을 때 예외가 발생하지 않아야 한다.")
    void validCarNames_shouldPass() {
        assertThatCode(() -> InputValidator.validateCarNames("pobi,woni,jun"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("빈 값이 입력되면 IllegalArgumentException 예외가 발생한다.")
    void emptyCarName_shouldThrow() {
        assertThatThrownBy(() -> InputValidator.validateCarNames(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름을 입력해 주세요.");
    }

    @Test
    @DisplayName("자동차 이름이 6자 이상 입력되면 IllegalArgumentException 예외가 발생한다.")
    void carNameTooLong_shouldThrow() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobiiii"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 쉼표(,)로 구분된 1~5자 영문자의 이름이어야 합니다.");
    }

    @Test
    @DisplayName("쉼표가 아닌 다른 구분자(|)가 들어가면 IllegalArgumentException 예외가 발생한다.")
    void wrongDelimiter_shouldThrow() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobi|woni|jun"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 쉼표(,)로 구분된 1~5자 영문자의 이름이어야 합니다.");
    }

    @Test
    @DisplayName("영문자가 아닌 다른 문자가 포함된 경우 IllegalArgumentException 예외가 발생한다.")
    void notAlphabeticName_shouldThrow() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("pobi1,woni,jun"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 쉼표(,)로 구분된 1~5자 영문자의 이름이어야 합니다.");
    }

    @Test
    @DisplayName("공백이 이름에 포함된 경우 IllegalArgumentException 예외가 발생한다.")
    void nameWithSpace_shouldThrow() {
        assertThatThrownBy(() -> InputValidator.validateCarNames("po bi,woni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 쉼표(,)로 구분된 1~5자 영문자의 이름이어야 합니다.");
    }

    @Test
    @DisplayName("정상적인 형식대로 시도할 횟수를 입력했을 때 예외가 발생하지 않아야 한다.")
    void validTryCount_shouldPass() {
        assertThatCode(() -> InputValidator.validateTryCount("5"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("시도할 횟수가 0 이하일 경우, IllegalArgumentException 예외가 발생한다.")
    void tryCountLessThanOne_shouldThrow() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 1 이상이어야 합니다.");
    }

    @Test
    @DisplayName("시도할 횟수가 정수가 아닐 경우, IllegalArgumentException 예외가 발생한다.")
    void tryCountNotNumber_shouldThrow() {
        assertThatThrownBy(() -> InputValidator.validateTryCount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 정수로 입력해야 합니다.");
    }
}
