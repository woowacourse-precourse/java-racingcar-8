package racingcar;

import org.junit.jupiter.api.Test;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class ValidationTest {


    @Test
    void validateTest1() {

        assertSimpleTest(() -> {
                    assertThatThrownBy(() -> Validation.validateCarNames(new String[]{"aa", "bbbbbb"}))
                            .isInstanceOf(IllegalArgumentException.class);
                }
        );
    }

    @Test
    void validateTest2() {

        assertSimpleTest(() -> {
                    assertThatThrownBy(() -> Validation.validateNoAttempts(0))
                            .isInstanceOf(IllegalArgumentException.class);
                }
        );
    }
}


