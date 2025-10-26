package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

public class ValidatorTest {
    @DisplayName("자동차 이름 유효성 검사 (성공)")
    @Test
    void validCarNames() {
        // given
        String input = "pobi,woni,jun";

        // when & then (예외가 발생하지 않아야 함)
        Validator.validateCarNames(input);
    }

    @DisplayName("자동차 이름 유효성 검사 (실패 - 5자 초과)")
    @Test
    void carNameTooLong() {
        // given
        String input = "pobi,javajigi";

        // when & then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.validateCarNames(input))
                .withMessageContaining("5자 이하");
    }

    @DisplayName("자동차 이름 유효성 검사 (실패 - 공백 포함)")
    @ParameterizedTest
    @ValueSource(strings = {"pobi,,jun", "pobi, ,jun"})
    void carNameBlank() {
        // given
        String input = "pobi,,jun";

        // when & then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.validateCarNames(input))
                .withMessageContaining("공백일 수 없습니다");
    }

    @DisplayName("시도 횟수 유효성 검사 (성공)")
    @Test
    void validTryCount() {
        // given
        String input = "5";

        // when & then (예외가 발생하지 않아야 함)
        Validator.validateTryCount(input);
    }

    @DisplayName("시도 횟수 유효성 검사 (실패 - 숫자가 아님)")
    @ParameterizedTest
    @ValueSource(strings = {"a", " "})
    void tryCountNotNumber() {
        // given
        String input = "a";

        // when & then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.validateTryCount(input))
                .withMessageContaining("숫자만 입력");
    }

    @DisplayName("시도 횟수 유효성 검사 (실패 - 0 이하)")
    @ParameterizedTest
    @ValueSource(strings = {"0", "-1"})
    void tryCountZeroOrLess() {
        // given
        String input = "0";

        // when & then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> Validator.validateTryCount(input))
                .withMessageContaining("1 이상의 정수");
    }
}