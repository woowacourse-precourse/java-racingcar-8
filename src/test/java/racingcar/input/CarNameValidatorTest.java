package racingcar.input;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarNameValidatorTest {

    @Test
    @DisplayName("carName중 길이가 5가 넘는 입력이 있으면 IllegalArgumentException이 발생한다")
    void lengthTest() {
        CarNameValidator carNameValidator = new CarNameValidator();
        String[] carNames = {"pobi", "woni", "wowow", "123456"};

        assertSimpleTest(() ->
                assertThatThrownBy(() -> carNameValidator.validate(carNames))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("carName중 숫자, 영문자가 아닌 입력이 있으면 IllegalArgumentException이 발생한다")
    void patternTest() {
        CarNameValidator carNameValidator = new CarNameValidator();
        String[] carNames = {"pobi", "woni", "a12cd", "ryul!"};

        assertSimpleTest(() ->
                assertThatThrownBy(() -> carNameValidator.validate(carNames))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

}