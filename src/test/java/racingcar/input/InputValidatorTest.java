package racingcar.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class InputValidatorTest {

    private final InputValidator validator = new InputValidator();

    // -------------------- 자동차 이름 검증 --------------------

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외 발생")
    void 자동차_이름이_5자를_넘으면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("abcdef,pobi", "5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자");
    }

    @Test
    @DisplayName("자동차 이름에 공백만 있으면 예외 발생")
    void 자동차_이름이_공백이면_예외_발생() {
        assertThatThrownBy(() -> validator.validate(" ,pobi", "5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("공백");
    }

    @Test
    @DisplayName("자동차 이름이 비어 있으면 예외 발생")
    void 자동차_이름이_비어있으면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("", "5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");
    }

    @Test
    @DisplayName("자동차 이름 입력이 null이면 예외 발생")
    void 자동차_이름이_null이면_예외_발생() {
        assertThatThrownBy(() -> validator.validate(null, "3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어");
    }

    // -------------------- 시도 횟수 검증 --------------------

    @Test
    @DisplayName("시도 횟수가 숫자가 아니면 예외 발생")
    void 시도_횟수가_숫자가_아니면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("pobi,woni", "five"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    @DisplayName("시도 횟수가 음수면 예외 발생")
    void 시도_횟수가_음수면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("pobi,woni", "-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

    @Test
    @DisplayName("시도 횟수가 0이면 예외 발생")
    void 시도_횟수가_0이면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("pobi,woni", "0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

    @Test
    @DisplayName("시도 횟수가 공백이면 예외 발생")
    void 시도_횟수가_공백이면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("pobi,woni", " "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    @DisplayName("시도 횟수가 비어 있으면 예외 발생")
    void 시도_횟수가_비어있으면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("pobi,woni", ""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자");
    }

    @Test
    @DisplayName("시도 횟수가 null이면 예외 발생")
    void 시도_횟수가_null이면_예외_발생() {
        assertThatThrownBy(() -> validator.validate("pobi,woni", null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // -------------------- 정상 입력 --------------------

    @Test
    @DisplayName("정상 입력 시 ParsedInput 객체 반환")
    void 정상적인_입력은_ParsedInput_반환() {
        ParsedInput input = validator.validate("pobi,woni,jun", "3");
        assertThat(input.getCarNames()).containsExactly("pobi", "woni", "jun");
        assertThat(input.getTryCount()).isEqualTo(3);
    }
}
