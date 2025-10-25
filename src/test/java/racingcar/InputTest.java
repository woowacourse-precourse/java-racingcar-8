package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.service.InputValidator;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class InputTest {

    @Test
    @DisplayName("구분자 여부 테스트(다른 구분자 사용)")
    void inputValidatorTest1() {
        InputValidator inputValidator = new InputValidator();
        assertThatThrownBy(() -> inputValidator.carInputValidator("pobi.woni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 쉼표(,)로 구분되어야 합니다.");

    }

    @Test
    @DisplayName("구분자 여부 테스트(마지막 문자가 구분자로 끝날 때")
    void inputValidatorTest2() {
        InputValidator inputValidator = new InputValidator();
        assertThatThrownBy(() -> inputValidator.carInputValidator("pobi,woni,"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("마지막 문자는 구분자일 수 없습니다.");

    }

    @Test
    @DisplayName("구분자 여부 테스트(참여자가 한 명)")
    void inputValidatorTest3() {
        InputValidator inputValidator = new InputValidator();
        assertThatCode(() -> inputValidator.carInputValidator("pobi"))
                .doesNotThrowAnyException();

    }

    @Test
    @DisplayName("구분자 여부 테스트(정상)")
    void inputValidatorTest4() {
        InputValidator inputValidator = new InputValidator();
        assertThatCode(() -> inputValidator.carInputValidator("pobi,woni"))
                .doesNotThrowAnyException();

    }
}
