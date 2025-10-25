package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.service.InputValidator;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class InputTest {

    @Test
    @DisplayName("다른 구분자 사용 테스트")
    void otherDelimeterTest() {
        InputValidator inputValidator = new InputValidator();
        assertThatThrownBy(() -> inputValidator.carInputValidator("pobi.woni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 쉼표(,)로 구분되어야 합니다.");

    }

    @Test
    @DisplayName("마지막 문자가 구분자인 경우 테스트")
    void lastDelimeterTest() {
        InputValidator inputValidator = new InputValidator();
        assertThatThrownBy(() -> inputValidator.carInputValidator("pobi,woni,"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("마지막 문자는 구분자일 수 없습니다.");

    }

    @Test
    @DisplayName("문자열 사이 공백 테스트")
    void blankStringTest() {
        InputValidator inputValidator = new InputValidator();
        assertThatThrownBy(() -> inputValidator.carInputValidator("pobi,,woni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 문자열이 포함되어 있습니다.");
    }

    @Test
    @DisplayName("참여자가 한 명인 경우 테스트")
    void oneRacerTest() {
        InputValidator inputValidator = new InputValidator();
        assertThatCode(() -> inputValidator.carInputValidator("pobi"))
                .doesNotThrowAnyException();

    }

    @Test
    @DisplayName("정상 입력 테스트")
    void successTest() {
        InputValidator inputValidator = new InputValidator();
        assertThatCode(() -> inputValidator.carInputValidator("pobi,woni"))
                .doesNotThrowAnyException();
    }
}
