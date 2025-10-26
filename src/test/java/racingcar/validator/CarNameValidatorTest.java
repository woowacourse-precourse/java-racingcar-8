package racingcar.validator;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarNameValidatorTest {
    @Test
    void validate_유효한_이름_예외없음() {
        assertThatCode(() -> CarNameValidator.validate("pobi"))
                .doesNotThrowAnyException();
    }

    @Test
    void validate_5자_이름_예외없음() {
        assertThatCode(() -> CarNameValidator.validate("javac"))
                .doesNotThrowAnyException();
    }

    @Test
    void validate_1자_이름_예외없음() {
        assertThatCode(() -> CarNameValidator.validate("a"))
                .doesNotThrowAnyException();
    }

    @Test
    void validate_6자_초과_예외발생() {
        assertThatThrownBy(() -> CarNameValidator.validate("pobiiii"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    void validate_빈문자열_예외발생() {
        assertThatThrownBy(() -> CarNameValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    void validate_null_예외발생() {
        assertThatThrownBy(() -> CarNameValidator.validate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }

    @Test
    void validate_공백문자열_예외발생() {
        assertThatThrownBy(() -> CarNameValidator.validate("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어있을 수 없습니다");
    }
}

