package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ValidatorTest {
    Validator testValidator = new Validator();

    @DisplayName("5글자 이상의 자동차 이름 입력에 오류를 발생한다.")
    @Test
    void 자동차이름_글자수_테스트() {
        String name = "minjuu";

        assertThatThrownBy(() -> testValidator.validateName(name))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
