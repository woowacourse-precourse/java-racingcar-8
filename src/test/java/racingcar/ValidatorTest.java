package racingcar;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatNoException;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidatorTest {

    @Test
    void 자동차_이름이_5자_초과하면_예외_발생() {
        var carNames = List.of("pobi", "tjdakf");

        assertThatThrownBy(() -> Validator.validateCarNameLength(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하로만 지정할 수 있습니다.");
    }

    @Test
    void 자동차_이름_5자_이하_모두_허용() {
        var carNames = List.of("pobi", "");

        assertThatNoException()
                .isThrownBy(() -> Validator.validateCarNameLength(carNames));
    }
}