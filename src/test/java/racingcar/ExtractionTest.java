package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;



import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExtractionTest {


    @Test
    @DisplayName("Extraction Test")
    void carNameExtractionTest() {
       String[] actualCarNames = Extraction.extract("pobi,woni,jun",",");
       assertArrayEquals(new String[] {"pobi", "woni","jun"}, actualCarNames, () -> "자동차 이름 추출 실패.");

    }
    @Test
    void noCarNameErrorTest() {
        assertSimpleTest(() -> {
                    assertThatThrownBy(() -> Extraction.extract("", ","))
                            .isInstanceOf(IllegalArgumentException.class);
                }
        );
    }

    @Test
    void wrongDelimiterErrorTest() {
        assertSimpleTest(() -> {
                    assertThatThrownBy(() -> Extraction.extract("pobi:woni", ","))
                            .isInstanceOf(IllegalArgumentException.class);
                }
        );
    }

}