package racingcar;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ValidatorTest {

    @Test
    void 자동차_이름이_5자를_초과하면_예외발생() {
        List<String> carNames = Arrays.asList("pobiii", "woni");
        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5자 이하");
    }

    @Test
    void 자동차_이름이_빈값이면_예외발생() {
        List<String> carNames = Arrays.asList("", "woni");
        assertThatThrownBy(() -> Validator.validateCarNames(carNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있을 수 없습니다");
    }

    @Test
    void 시도횟수가_음수이면_예외발생() {
        assertThatThrownBy(() -> Validator.validateTryCount(-3))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상");
    }

    @Test
    void 시도횟수가_문자면_예외발생() {
        assertThatThrownBy(() -> Validator.parseTryCount("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자만 입력 가능합니다");
    }
}
