package racingcar.input;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TryCountInputParserTest {

    @Test
    @DisplayName("TryCount로 숫자가 아닌 입력이 들어오면 파싱중 예외가 발생한다")
    void parseExceptionTest() {
        TryCountInputParser tryCountInputParser = new TryCountInputParser();

        String invalidInput = "1c";

        assertSimpleTest(() ->
                assertThatThrownBy(() -> tryCountInputParser.parse(invalidInput))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("TryCount로 숫자로만 구성된 입력이 들어오면 파싱에 성공한다")
    void parseTest() {
        TryCountInputParser tryCountInputParser = new TryCountInputParser();

        String validPositiveInput = "1";
        assertEquals(1, tryCountInputParser.parse(validPositiveInput));
    }

    @Test
    @DisplayName("TryCount로 1 ~ 30이 아닌 값이 들어오면 IllegalArgumentException이 발생한다")
    void rangeTest() {
        TryCountInputParser tryCountInputParser = new TryCountInputParser();

        String zeroInput = "0";
        String over30Input = "31";
        String negativeInput = "-1";

        assertSimpleTest(() ->
                assertThatThrownBy(() -> tryCountInputParser.parse(zeroInput))
                        .isInstanceOf(IllegalArgumentException.class)
        );

        assertSimpleTest(() ->
                assertThatThrownBy(() -> tryCountInputParser.parse(over30Input))
                        .isInstanceOf(IllegalArgumentException.class)
        );

        assertSimpleTest(() ->
                assertThatThrownBy(() -> tryCountInputParser.parse(negativeInput))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
}