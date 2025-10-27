package racingcar.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidationsTest {

    @Test
    void 빈_이름_목록이면_예외() {
        assertThatThrownBy(() -> Validations.validateNames(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름에_공백만_있는_경우_예외() {
        assertThatThrownBy(() -> Validations.validateNames(List.of(" ")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_6자_이상이면_예외() {
        assertThatThrownBy(() -> Validations.validateNames(List.of("abcdef")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도횟수가_0이면_예외() {
        assertThatThrownBy(() -> Validations.validateAttempts(0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도횟수가_음수면_예외() {
        assertThatThrownBy(() -> Validations.validateAttempts(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
