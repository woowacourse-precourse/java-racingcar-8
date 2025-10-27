package racingcar.validator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarNameValidatorTest {

    @DisplayName("유효한 이름(비어있지 않고, 길이 5자 이하)은 통과")
    @Test
    void 유효한_이름_통과() {
        assertThatCode(() -> CarNameValidator.validate("pobi"))
                .doesNotThrowAnyException();
    }

    @DisplayName("빈 문자열이면 예외 발생")
    @Test
    void 빈_문자열_예외() {
        assertThatThrownBy(() -> CarNameValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("공백만 있는 이름이면 예외 발생")
    @Test
    void 공백만_있는_문자열_예외() {
        assertThatThrownBy(() -> CarNameValidator.validate("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("6자 이상 이름이면 예외 발생")
    @Test
    void 이름_5자_초과_예외() {
        assertThatThrownBy(() -> CarNameValidator.validate("abcdef")) // 6글자
                .isInstanceOf(IllegalArgumentException.class);
    }
}