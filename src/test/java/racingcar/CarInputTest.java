package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.service.CarInputValidator;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.*;

public class CarInputTest {

    @Test
    @DisplayName("다른 구분자 사용 테스트")
    void otherDelimeterTest() {
        CarInputValidator carInputValidator = new CarInputValidator();
        assertThatThrownBy(() -> carInputValidator.carInputValidator("pobi.woni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 쉼표(,)로 구분되어야 합니다.");

    }

    @Test
    @DisplayName("마지막 문자가 구분자인 경우 테스트")
    void lastDelimeterTest() {
        CarInputValidator carInputValidator = new CarInputValidator();
        assertThatThrownBy(() -> carInputValidator.carInputValidator("pobi,woni,"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("마지막 문자는 구분자일 수 없습니다.");

    }

    @Test
    @DisplayName("이름 공백 테스트")
    void nameBlankTest() {
        CarInputValidator carInputValidator = new CarInputValidator();
        assertThatThrownBy(() -> carInputValidator.carInputValidator("po bi,woni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름에는 공백이 포함될 수 없습니다.");
    }

    @Test
    @DisplayName("문자열 사이 공백 테스트")
    void blankStringTest() {
        CarInputValidator carInputValidator = new CarInputValidator();
        assertThatThrownBy(() -> carInputValidator.carInputValidator("pobi,,woni"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("빈 문자열이 포함되어 있습니다.");
    }

    @Test
    @DisplayName("참여자가 한 명인 경우 테스트")
    void oneRacerTest() {
        CarInputValidator carInputValidator = new CarInputValidator();
        assertThat(carInputValidator.carInputValidator("pobi")).isEqualTo(List.of("pobi"));
    }

    @Test
    @DisplayName("정상 입력 테스트")
    void successTest() {
        CarInputValidator carInputValidator = new CarInputValidator();
        assertThat(carInputValidator.carInputValidator("pobi,woni")).isEqualTo(List.of("pobi","woni"));
    }
}
