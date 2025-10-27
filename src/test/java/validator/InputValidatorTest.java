package validator;

import static camp.nextstep.edu.missionutils.test.Assertions.*;
import static org.assertj.core.api.Assertions.*;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

class InputValidatorTest extends NsTest {

    @Test
    void 사용자_입력_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> {
                    InputValidator.validateUserInput("ruler,chovy;kiin");
                })
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("사용자의 입력값이 올바르지 않습니다.")
        );
    }

    @Test
    void 사용자_입력_특수문자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> {
                    InputValidator.validateUserInput("ru^er,ch!vy;k@in");
                })
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("사용자의 입력값이 올바르지 않습니다.")
        );
    }

    @Override
    protected void runMain() {

    }
}