package racingcar;

import org.junit.jupiter.api.Test;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class ValidationTest {


    @Test
    void validateTest() {

        assertSimpleTest(() -> {
                    assertThatThrownBy(() -> Validation.validate(new String[]{"aa", "bbbbbb"}))
                            .isInstanceOf(IllegalArgumentException.class);
                }
        );
    }
}


