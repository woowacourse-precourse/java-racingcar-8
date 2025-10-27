package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CarNameValidatorTest {

    @Test
    @DisplayName("정상 이름은 통과한다")
    void validateValidName() {
        CarNameValidator.validate("pobi"); // 예외 없음
    }

    @Test
    @DisplayName("빈 문자열이면 예외 발생")
    void validateEmptyName() {
        assertThatThrownBy(() -> CarNameValidator.validate(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름이 6자 이상이면 예외 발생")
    void validateTooLongName() {
        assertThatThrownBy(() -> CarNameValidator.validate("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}