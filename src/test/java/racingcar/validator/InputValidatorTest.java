package racingcar.validator;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {

    @Test
    void 정상적인_자동차_이름_목록은_예외가_발생하지_않는다() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");

        // when & then
        assertThatCode(() -> InputValidator.validateCarNames(names))
                .doesNotThrowAnyException();
    }

    @Test
    void null_이름_목록이면_예외가_발생한다() {

        List<String> names = null;

        assertThatThrownBy(() -> InputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름 목록이 null입니다.");
    }

    @Test
    void 빈_이름_목록이면_예외가_발생한다() {
        // given
        List<String> names = List.of();

        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름 목록이 비어있습니다.");
    }

    @Test
    void 자동차가_2대_미만이면_예외가_발생한다() {
        // given
        List<String> names = List.of("pobi");

        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차는 최소");
    }

    @Test
    void 자동차_리스트에_빈_이름이_포함되어_있으면_예외가_발생한다() {
        // given
        List<String> names = List.of("pobi", "", "jun");

        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    void 공백만_있는_이름이_포함되어_있으면_예외가_발생한다() {
        // given
        List<String> names = List.of("pobi", "   ", "jun");

        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 비어있을 수 없습니다.");
    }

    @Test
    void 이름이_5자를_초과하면_예외가_발생한다() {
        // given
        List<String> names = List.of("pobi", "javaji", "jun");

        // when & then
        assertThatThrownBy(() -> InputValidator.validateCarNames(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은");
    }

    @Test
    void 정상적인_시도_횟수는_예외가_발생하지_않는다() {
        // given
        int count = 5;

        // when & then
        assertThatCode(() -> InputValidator.validateRoundCount(count))
                .doesNotThrowAnyException();
    }

    @Test
    void 시도_횟수가_0이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateRoundCount(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는");
    }

    @Test
    void 시도_횟수가_음수면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateRoundCount(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는");
    }

    @Test
    void 시도_횟수가_null이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateAndParseRoundCount(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수를 입력해주세요");
    }

    @Test
    void 시도_횟수가_빈_문자열이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateAndParseRoundCount(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수를 입력해주세요");
    }

    @Test
    void 시도_횟수가_문자면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateAndParseRoundCount("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 정수 숫자여야 합니다.");
    }

    @Test
    void 시도_횟수가_문자와_숫자_혼합이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateAndParseRoundCount("5a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 정수 숫자여야 합니다.");
    }

    @Test
    void 시도_횟수가_소수점이면_예외가_발생한다() {
        assertThatThrownBy(() -> InputValidator.validateAndParseRoundCount("5.5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("시도 횟수는 정수 숫자여야 합니다.");
    }
}