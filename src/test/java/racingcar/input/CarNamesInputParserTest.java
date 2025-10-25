package racingcar.input;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;

class CarNamesInputParserTest {

    @Test
    @DisplayName("정상적인 CarNames 입력 문자열이 주어지면 파싱이 가능하다")
    void parseTest() {
        CarNamesInputParser carNamesInputParser = new CarNamesInputParser();
        String carNamesInputRaw = "pobi,woni,ryul";

        Cars cars = carNamesInputParser.parse(carNamesInputRaw);

        assertEquals(3, cars.getValue().size());
        assertEquals("pobi", cars.getValue().get(0).getName());
        assertEquals("woni", cars.getValue().get(1).getName());
        assertEquals("ryul", cars.getValue().get(2).getName());
    }

    @Test
    @DisplayName("비정상적인 CarNames 입력 문자열이 주어지면 파싱이 불가능하다")
    void parseExceptionTest() {
        CarNamesInputParser carNamesInputParser = new CarNamesInputParser();
        String tooLongInput = "pobi,woni,ryul125,";

        assertSimpleTest(() ->
                assertThatThrownBy(() -> carNamesInputParser.parse(tooLongInput))
                        .isInstanceOf(IllegalArgumentException.class)
        );

        String patternInvalidInput = "pobi,woni,ry u!";

        assertSimpleTest(() ->
                assertThatThrownBy(() -> carNamesInputParser.parse(patternInvalidInput))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


}